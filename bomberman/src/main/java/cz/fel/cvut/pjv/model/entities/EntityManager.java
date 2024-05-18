package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.tiles.Tile;

import java.awt.*;
import java.io.PrintWriter;
import java.util.ArrayList;

public class EntityManager {

    private Controller controller;
    private Player player;

    private ArrayList<Entity> AllGhosts;
    private ArrayList<Entity> AllExplosions;
    private ArrayList<Entity> Bombs;
    private int ghostCount;

    public EntityManager(Controller controller, Player player) {
        this.controller = controller;
        this.player = player;
        AllGhosts = new ArrayList<>();
        AllExplosions = new ArrayList<>();
        Bombs = new ArrayList<>();
    }

    public void addGhost(Entity e) {
        AllGhosts.add(e);
        ghostCount++;
    }

    public void addExplosion(Entity e) {
        AllExplosions.add(e);
    }

    public void addBomb(Entity e) {
        Bombs.add(e);
    }

    public void tick() {
        for (int i = 0; i < AllGhosts.size();) {
            Ghost e = (Ghost) AllGhosts.get(i);
            e.tick();
            e.updateRect();
            if (e.getHealth() <= 0) {
                AllGhosts.remove(e);
            } else {
                i++;
            }
        }
        for (int j = 0; j < Bombs.size();) {
            Bomb b = (Bomb) Bombs.get(j);
            b.tick();
            if (b.getTtl() <= 0) {
                Bombs.remove(b);
                b.explode();
            } else {
                b.decreaseTtl();
                j++;
            }
        }
        for (int i = 0; i < AllExplosions.size();) {
            Explosion e = (Explosion) AllExplosions.get(i);
            e.tick();
            if (e.getDuration() <= 0) {
                AllExplosions.remove(e);
            } else {
                i++;
            }
        }
        player.tick();
    }

    public void saveGhostsAndBombs(PrintWriter writer) {
        for (Entity ghost : AllGhosts) {
            Ghost e = (Ghost) ghost;
            e.roundCoords();
            e.x = e.x * Tile.TILE_WIDTH;
            e.y = e.y * Tile.TILE_HEIGHT;
            writer.println(e.getX() + " " + e.getY() + " " + e.getID());
        }

        for (Entity bomb : Bombs) {
            Bomb b = (Bomb) bomb;
            writer.println(b.x + " " + b.y);
        }
    }

    public void render(Graphics g) {
        for (Entity entity : AllExplosions) { // rendering not ready
            Explosion explosion = (Explosion) entity;
            explosion.render(g);
        }

        for (Entity ghost : AllGhosts) {
            Ghost e = (Ghost) ghost;
            e.render(g);
        }

        for (Entity bomb : Bombs) {
            Bomb b = (Bomb) bomb;
            b.render(g);
        }
        player.render(g);
    }

    public void collisionOfPlayerAndGhost() {
        for (Entity ghost : AllGhosts) {
            Ghost e = (Ghost) ghost;
            if (player.getRectangle().intersects(e.getRectangle())) {
                player.setAlive(false);
            }
        }
    }

    public void collisionOfCreatureAndExplosion() {
        for (Entity entity : AllExplosions) {
            Explosion explosion = (Explosion) entity;
            if (player.getRectangle().intersects(explosion.bounds)) {
                player.setAlive(false);
            }
            for (Entity ghost : AllGhosts) {
                Ghost e = (Ghost) ghost;
                if (e.getRectangle().intersects(explosion.bounds)) {
                    e.setAlive(false);
                }
            }

        }
    }

    // Getters and Setters

    public int getGhostCount() {
        return ghostCount;
    }

    public Controller getController() {
        return controller;
    }

    public Player getPlayer() {
        return player;
    }

    public ArrayList<Entity> getAllGhosts() {
        return AllGhosts;
    }

    public ArrayList<Entity> getAllExplosions() {
        return AllExplosions;
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void setAllGhosts(ArrayList<Entity> allGhosts) {
        AllGhosts = allGhosts;
    }

    public void setAllExplosions(ArrayList<Entity> allExplosions) {
        AllExplosions = allExplosions;
    }

    public ArrayList<Entity> getBombs() {
        return Bombs;
    }

    public boolean isBomb(int x, int y) {
        for (Entity bomb : Bombs) {
            if (bomb.getX() == x && bomb.getY() == y) {
                return true;
            }
        }
        return false;
    }

    public void setBombs(ArrayList<Entity> bombs) {
        Bombs = bombs;
    }
}
