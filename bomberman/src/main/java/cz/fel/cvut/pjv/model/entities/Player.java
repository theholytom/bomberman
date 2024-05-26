package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.model.Utilities;
import cz.fel.cvut.pjv.model.tiles.Tile;
import cz.fel.cvut.pjv.view.Animation;
import cz.fel.cvut.pjv.view.Assets;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents the player in the game.
 */
public class Player extends Creature {

    // Animations
    private Animation animDown, animUp, animLeft, animRight, playerDying;

    private int bombsAvailable = 8;
    private int bombStrength = 3;

    private boolean bombPlaced;
    private boolean pPressedOnce = false;
    private boolean quitPressed = false;
    private boolean savePressed = false;
    private boolean bombsFromStack = true;
    private int queue = 0;
    private Bomb lastPlacedBomb;

    private List<Bomb> bombStack;

    EntityManager em;

    public Player(Controller controller, float x, float y) {
        super(controller, x, y, Creature.PLAYER_WIDTH, Creature.PLAYER_HEIGHT);

        this.bounds.x = 6;
        this.bounds.y = 4;
        this.bounds.width = 16;
        this.bounds.height = 24;
        createRect(this);
        animDown = new Animation(100, Assets.playerDown);
        animUp = new Animation(100, Assets.playerUp);
        animLeft = new Animation(100, Assets.playerLeft);
        animRight = new Animation(100, Assets.playerRight);
        playerDying = new Animation(100, Assets.playerDying);
        setDying();

        bombStack = new ArrayList<>();
    }

    /**
     * Places bomb on the board.
     */
    private void placeBomb(){
        em = controller.getBoard().getEntityManager();
        if (em.getBombs().size() < bombsAvailable && queue > 0){
            Bomb b = new Bomb(controller, x, y);
            b.roundCoords();
            em.addBomb(b);
            Game.LOGGER.info("Bomb placed on x: " + (int) b.getX()/Tile.TILE_WIDTH + " , y: " + (int) b.getY()/Tile.TILE_HEIGHT);
            queue--;
            lastPlacedBomb = b;
            standingOnPlacedBomb(b);
        }
    }

    /**
     * Places bomb on the board from file.
     * @param x
     * @param y
     */
    public void placeBombFromFile(float x, float y) {
        Bomb b = new Bomb(controller, x, y);
        bombStack.add(b);
    }

    /**
     * Picks up boost from the board when standing on it.
     */
    public void pickUpBoost() {
        updateRect();
        if (controller.getBoard().isExploBoostPlaced()) {
            if (getRectangle().intersects(controller.getBoard().getExplosionBoostBounds())) {
                Game.LOGGER.info("EXPLOSION BOOST PICKED");
                setBombStrength(bombStrength + 2);
                controller.getBoard().setExploBoostPlaced(false);
                controller.getBoard().setTile(Tile.explosionBoost.getExplosionBoostX(), Tile.explosionBoost.getExplosionBoostY(), 0);
            }
        }
        if (controller.getBoard().isExtraBombPlaced()) {
            if (getRectangle().intersects(controller.getBoard().getExtraBombBounds())) {
                Game.LOGGER.info("EXTRA BOMB BOOST PICKED");
                setBombsAvailable(bombsAvailable + 1);
                controller.getBoard().setExtraBombPlaced(false);
                controller.getBoard().setTile(Tile.extraBombBoost.getExtraBombX(), Tile.extraBombBoost.getExtraBombY(), 0);
            }
        }
        if (controller.getBoard().isRunBoostPlaced()) {
            if (getRectangle().intersects(controller.getBoard().getRunBoostBounds())) {
                Game.LOGGER.info("RUNNING BOOST PICKED");
                setSpeed(speed + 0.5f);
                controller.getBoard().setRunBoostPlaced(false);
                controller.getBoard().setTile(Tile.runningBoost.getRunBoostX(), Tile.runningBoost.getRunBoostY(), 0);
            }
        }
    }

    /**
     * Updates the state of the player.
     */
    @Override
    public void tick() {
        // animations
        animDown.tick();
        animUp.tick();
        animLeft.tick();
        animRight.tick();
        if (!this.isAlive()) {
            dying--;
            if (dying == 0) {
                die();
            }
            if (dying % 15 == 0) {
                playerDying.tick();
            }
        }
        // movement
        getInput();
        move();
        controller.getGameCamera().centerOnEntity(this);
        if (bombsFromStack) {
            em = controller.getBoard().getEntityManager();
            for (Bomb b : bombStack) {
                em.addBomb(b);
                lastPlacedBomb = b;
                standingOnPlacedBomb(b);
            }
            bombsFromStack = false;
        }
    }

    /**
     * Processes the player's input.
     */
    public void getInput() {
        xMove = 0;
        yMove = 0;

        if (this.isAlive()) {

            if (controller.getKeyManager().isUp()) {
                yMove = -speed;
            }
            if (controller.getKeyManager().isDown()) {
                yMove = speed;
            }
            if (controller.getKeyManager().isLeft()) {
                xMove = -speed;
            }
            if (controller.getKeyManager().isRight()) {
                xMove = speed;
            }
            pickUpBoost();
            controller.getBoard().getEntityManager().collisionOfPlayerAndGhost();
            controller.getBoard().getEntityManager().collisionOfCreatureAndExplosion();

            if (controller.getBoard().isGateOpened() && getRectangle().intersects(controller.getBoard().getGateBounds()) && this.isAlive()) {
                Game.LOGGER.info("You won");
                JOptionPane.showMessageDialog(controller.getGame().getGameView().getFrame(), "You won", "Congratulation", JOptionPane.INFORMATION_MESSAGE);
                controller.getGame().getGameView().getFrame().dispose();
                controller.getGame().setRunning(false);
            }
            if (controller.getKeyManager().isBomb() && bombsAvailable > 0 && !bombPlaced) {
                queue++;
                placeBomb();
                bombPlaced = true;
            }
            if (!controller.getKeyManager().isBomb()) {
                bombPlaced = false;
            }
            if (!controller.getKeyManager().isPause() && pPressedOnce) {
                pPressedOnce = false;
            }
            if (controller.getKeyManager().isPause() && !controller.getGame().isPause() && !pPressedOnce) {
                controller.getGame().setPause(true);
                Game.LOGGER.info("Game paused");
                pPressedOnce = true;
            }
            if (controller.getKeyManager().isPause() && controller.getGame().isPause() && !pPressedOnce) {
                controller.getGame().setPause(false);
                Game.LOGGER.info("Game resumed");
                pPressedOnce = true;
            }
            if (!controller.getKeyManager().isQuit() && quitPressed) {
                quitPressed = false;
            }
            if (controller.getKeyManager().isQuit() && !quitPressed) {
                quitPressed = true;
                if (!controller.getGame().isPause()) {
                    controller.getGame().setPause(true);
                }
                int response = JOptionPane.showConfirmDialog(null, "Do you really want to quit?", "Confirm",
                        JOptionPane.YES_NO_OPTION,  JOptionPane.QUESTION_MESSAGE);
                if (response == JOptionPane.YES_OPTION) {
                    controller.getGame().getGameView().getFrame().dispose();
                    Game.LOGGER.info("Game quit");
                } if (response == JOptionPane.NO_OPTION || response == JOptionPane.CLOSED_OPTION) {
                    // Manually trigger keyReleased method -- because when the dialog opens, the focus is not on the game window
                    // and therefore the keyReleased method does not get triggered
                    KeyEvent ke = new KeyEvent(controller.getGame().getGameView().getFrame(), KeyEvent.KEY_RELEASED, System.currentTimeMillis(), 0, KeyEvent.VK_ESCAPE, KeyEvent.CHAR_UNDEFINED);
                    controller.getKeyManager().keyReleased(ke);
                    Game.LOGGER.info("Game paused");
                }
            }
            if (controller.getKeyManager().isSave() && !savePressed) {
                savePressed = true;
                if (!controller.getGame().isPause()) {
                    controller.getGame().setPause(true);
                    Game.LOGGER.info("Game paused");
                }
                while (true) {
                    String userInput = JOptionPane.showInputDialog(null, "Saved game filename", "Save the Game", JOptionPane.PLAIN_MESSAGE);
                    if (userInput == null) {
                        KeyEvent ke = new KeyEvent(controller.getGame().getGameView().getFrame(), KeyEvent.KEY_RELEASED, System.currentTimeMillis(), 0, KeyEvent.VK_U, KeyEvent.CHAR_UNDEFINED);
                        controller.getKeyManager().keyReleased(ke);
                        break;
                    } else {
                        if (!Objects.equals(userInput, "")) {
                            if (Utilities.isValidFilename(userInput)) {
                                Path filePath = Paths.get("src/main/resources/boards/" + userInput);
                                Path pathWithExtension = Paths.get("src/main/resources/boards/" + userInput + ".txt");
                                if (!Files.exists(filePath) && !Files.exists(pathWithExtension)) {
                                    try {
                                        controller.getBoard().saveGameToFile(userInput);
                                        controller.getGame().getGameView().getFrame().dispose();
                                    } catch (FileNotFoundException e) {
                                        throw new RuntimeException(e);
                                    }
                                    break;
                                } else {
                                    JOptionPane.showMessageDialog(controller.getGame().getGameView().getFrame(), "Filename taken", "Error", JOptionPane.INFORMATION_MESSAGE);
                                }
                            } else {
                                JOptionPane.showMessageDialog(controller.getGame().getGameView().getFrame(), "Filename contains invalid characters", "Error", JOptionPane.INFORMATION_MESSAGE);
                            }
                        } else {
                            JOptionPane.showMessageDialog(controller.getGame().getGameView().getFrame(), "Enter filename", "Error", JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                }
            }
            if (!controller.getKeyManager().isSave() && savePressed) {
                savePressed = false;
            }
        }
    }

    /**
     * Renders the player.
     * @param g graphics object
     */
    @Override
    public void render(Graphics g) {
        g.drawImage(getCurrentAnimationFrame(), (int) (x - controller.getGameCamera().getxOffset()),
                (int) (y - controller.getGameCamera().getyOffset()), width, height, null);
    }

    /**
     * Gets the current frame of the player to render.
     * @return current frame of the player
     */
    private BufferedImage getCurrentAnimationFrame() {
        if (!this.isAlive()) {
            return playerDying.getCurrentFrame();
        } else if (xMove < 0) {
            return animLeft.getCurrentFrame();
        } else if (xMove > 0) {
            return animRight.getCurrentFrame();
        } else if (yMove < 0) {
            return animUp.getCurrentFrame();
        } else if (yMove > 0){
            return animDown.getCurrentFrame();
        } else {
            return Assets.images.get("playerDefault");
        }
    }

    /**
     * Resets the player's position to the spawn point or ends the game if the player has no lives left.
     */
    @Override
    public void die() {
        if (getHealth() == 1) {
            Game.LOGGER.info("The game is over");
            JOptionPane.showMessageDialog(controller.getGame().getGameView().getFrame(), "You lost", "Game over", JOptionPane.INFORMATION_MESSAGE);
            controller.getGame().getGameView().getFrame().dispose();
        } else {
            setAlive(true);
            setX(controller.getBoard().getSpawnX() * Tile.TILE_WIDTH);
            setY(controller.getBoard().getSpawnY() * Tile.TILE_HEIGHT);
            setDying();
            setHealth(health - 1);
            Game.LOGGER.info("You died, lives remaining: " + health);
            controller.getBoard().getEntityManager().getBombs().clear();
        }
    }

    /**
     * Rounds the player's coordinates to the nearest tile and saves them.
     */
    public void saveAndRoundPlayerCoords(PrintWriter writer) {
        roundCoords();
        writer.println((int) x + " " + (int) y);
    }

    // GETTERS AND SETTERS

    public int getBombsAvailable() {
        return bombsAvailable;
    }

    public void setBombsAvailable(int bombsAvailable) {
        this.bombsAvailable = bombsAvailable;
    }

    public Bomb getLastPlacedBomb() {
        return lastPlacedBomb;
    }

    public int getBombStrength() {
        return bombStrength;
    }

    public void setBombStrength(int bombStrength) {
        this.bombStrength = bombStrength;
    }

    public List<Bomb> getBombStack() {
        return bombStack;
    }



}
