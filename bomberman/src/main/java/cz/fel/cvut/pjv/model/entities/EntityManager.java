package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.model.tiles.Tile;

import java.awt.*;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 * Manages all entities in the game.
 */
public class EntityManager {

    private Controller controller;
    private Player player;

    private ArrayList<Ghost> allGhosts;
    private ArrayList<Explosion> allExplosions;
    private ArrayList<Bomb> bombs;

    public EntityManager(Controller controller, Player player) {
        this.controller = controller;
        this.player = player;
        allGhosts = new ArrayList<>();
        allExplosions = new ArrayList<>();
        bombs = new ArrayList<>();
    }

    /**
     * Adds a ghost to the game.
     * @param ghost ghost to be added
     */
    public void addGhost(Ghost ghost) {
        allGhosts.add(ghost);
    }

    /**
     * Adds an explosion to the game.
     * @param e explosion to be added
     */
    public void addExplosion(Explosion e) {
        allExplosions.add(e);
    }

    /**
     * Adds a bomb to the game.
     * @param b bomb to be added
     */
    public void addBomb(Bomb b) {
        bombs.add(b);
    }

    /**
     * Updates the state of all entities in the game.
     */
    public void tick() {
        for (int i = 0; i < allGhosts.size();) {
            Ghost e = allGhosts.get(i);
            e.tick();
            e.updateRect();
            if (e.getHealth() <= 0) {
                allGhosts.remove(e);
            } else {
                i++;
            }
        }
        for (int j = 0; j < bombs.size();) {
            Bomb b = bombs.get(j);
            b.tick();
            if (b.getTtl() <= 0) {
                bombs.remove(b);
                b.explode();
                Game.LOGGER.info("Bomb exploded on x: " + (int) b.getX()/Tile.TILE_WIDTH + ", y: " + (int) b.getY()/Tile.TILE_HEIGHT);
            } else {
                b.decreaseTtl();
                j++;
            }
        }
        for (int i = 0; i < allExplosions.size();) {
            Explosion e = allExplosions.get(i);
            e.tick();
            if (e.getDuration() <= 0) {
                allExplosions.remove(e);
            } else {
                i++;
            }
        }
        player.tick();
    }

    /**
     * Saves the state of all entities in the game.
     * @param writer writer to write the state to
     */
    public void saveGhostsAndBombs(PrintWriter writer) {
        for (Ghost ghost : allGhosts) {
            ghost.roundCoords();
            ghost.x = ghost.x * Tile.TILE_WIDTH;
            ghost.y = ghost.y * Tile.TILE_HEIGHT;
            writer.println(ghost.getX() + " " + ghost.getY() + " " + ghost.getID());
        }

        for (Bomb bomb : bombs) {
            writer.println(bomb.x + " " + bomb.y);
        }
    }

    /**
     * Renders all entities in the game.
     * @param g graphics to render to
     */
    public void render(Graphics g) {
        for (Explosion explosion : allExplosions) { // rendering not ready
            explosion.render(g);
        }

        for (Ghost ghost : allGhosts) {
            ghost.render(g);
        }

        for (Bomb bomb : bombs) {
            bomb.render(g);
        }
        player.render(g);
    }

    /**
     * Checks for collisions between ghost and player in the game.
     */
    public void collisionOfPlayerAndGhost() {
        for (Ghost ghost : allGhosts) {
            if (player.getRectangle().intersects(ghost.getRectangle())) {
                player.setAlive(false);
            }
        }
    }

    /**
     * Checks for collisions between creature and explosion in the game.
     */
    public void collisionOfCreatureAndExplosion() {
        for (Explosion explosion : allExplosions) {
            if (player.getRectangle().intersects(explosion.bounds)) {
                player.setAlive(false);
            }
            for (Ghost ghost : allGhosts) {
                if (ghost.getRectangle().intersects(explosion.bounds)) {
                    ghost.setAlive(false);
                }
            }

        }
    }

    // Getters and Setters

    public int getGhostCount() {
        return allGhosts.size();
    }

    public Controller getController() {
        return controller;
    }

    public Player getPlayer() {
        return player;
    }

    public ArrayList<Ghost> getAllGhosts() {
        return allGhosts;
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    public ArrayList<Bomb> getBombs() {
        return bombs;
    }

    public boolean isBomb(int x, int y) {
        for (Bomb bomb : bombs) {
            if (bomb.getX() == x && bomb.getY() == y) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<Explosion> getAllExplosions() {
        return allExplosions;
    }
}
