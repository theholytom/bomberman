package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.tiles.Tile;
import cz.fel.cvut.pjv.view.Animation;
import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class Player extends Creature {

    // Animations
    private Animation animDown, animUp, animLeft, animRight;

    private int bombsAvailable = 8;
    private boolean bombPlaced;
    private boolean pPressedOnce = false;
    private boolean bombsFromStack = true;
    private int queue = 0;
    private Bomb lastPlacedBomb;
    private Rectangle playerRec;
    private int bombStrength = 3;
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

        bombStack = new ArrayList<>();
        System.out.println("arrayList created");
    }

    private void placeBomb(){
        em = controller.getBoard().getEntityManager();
        if (em.getBombs().size() < bombsAvailable && queue > 0){
            Bomb b = new Bomb(controller, x, y);
            b.roundCoords();
            em.addBomb(b);
            queue--;
            lastPlacedBomb = b;
            standingOnPlacedBomb(b);
        }
    }

    public void placeBombFromFile(float x, float y) {
        Bomb b = new Bomb(controller, x, y);
        bombStack.add(b);
        System.out.println("added to arrayList");
    }

    public void createRect(Player player) {
        playerRec = new Rectangle(player.bounds.x, player.bounds.y, player.bounds.width, player.bounds.height);
    }

    public void updateRect() {
        playerRec.x =(int) x + bounds.x;
        playerRec.y =(int) y + bounds.y;
    }

    public void walkTheGate() {
        // TODO - implement Player.walkTheGate
        throw new UnsupportedOperationException();
    }

    public void pickUpBoost() {
        // TODO - implement Player.pickUpBoost
        throw new UnsupportedOperationException();
    }

    @Override
    public void tick() {
        // animations
        animDown.tick();
        animUp.tick();
        animLeft.tick();
        animRight.tick();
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
                System.out.println("transferred to em");
            }
            bombsFromStack = false;
        }
    }

    public void getInput() {
        xMove = 0;
        yMove = 0;

        if (controller.getKeyManager().up) {
            yMove = -speed;
        }
        if (controller.getKeyManager().down) {
            yMove = speed;
        }
        if (controller.getKeyManager().left) {
            xMove = -speed;
        }
        if (controller.getKeyManager().right) {
            xMove = speed;
        }
        if (controller.getKeyManager().bomb && bombsAvailable > 0 && !bombPlaced) {
            queue++;
            placeBomb();
            bombPlaced = true;
        }
        if (!controller.getKeyManager().bomb) {
            bombPlaced = false;
        }
        if (!controller.getKeyManager().pause) {
            pPressedOnce = false;
        }
        if (controller.getKeyManager().pause && !controller.getGame().isPause() && !pPressedOnce) {
            controller.getGame().setPause(true);
            pPressedOnce = true;
        }
        if (controller.getKeyManager().pause && controller.getGame().isPause() && !pPressedOnce) {
            controller.getGame().setPause(false);
            pPressedOnce = true;
        }
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(getCurrentAnimationFrame(), (int) (x - controller.getGameCamera().getxOffset()),
                (int) (y - controller.getGameCamera().getyOffset()), width, height, null);
//        g.setColor(Color.red);
//        g.fillRect((int) (x + bounds.x - controller.getGameCamera().getxOffset()),
//                (int) (y + bounds.y - controller.getGameCamera().getyOffset()), bounds.width, bounds.height);

    }

    private BufferedImage getCurrentAnimationFrame() {
        if (xMove < 0) {
            return animLeft.getCurrentFrame();
        } else if (xMove > 0) {
            return animRight.getCurrentFrame();
        } else if (yMove < 0) {
            return animUp.getCurrentFrame();
        } else if (yMove > 0){
            return animDown.getCurrentFrame();
        } else {
            return Assets.playerDefault;
        }
    }

    public int getBombsAvailable() {
        return bombsAvailable;
    }

    public void setBombsAvailable(int bombsAvailable) {
        this.bombsAvailable = bombsAvailable;
    }

    public Bomb getLastPlacedBomb() {
        return lastPlacedBomb;
    }

    public Rectangle getPlayerRec() {
        return playerRec;
    }

    public int getBombStrength() {
        return bombStrength;
    }

    public void setBombStrength(int bombStrength) {
        this.bombStrength = bombStrength;
    }
}
