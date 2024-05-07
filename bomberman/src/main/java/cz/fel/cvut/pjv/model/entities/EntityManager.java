package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.tiles.Explosion;

import java.awt.*;
import java.util.ArrayList;

public class EntityManager {

    private Controller controller;
    private Player player;

    private ArrayList<Entity> AllGhosts;
    private ArrayList<Entity> AllExplosions;
    private ArrayList<Entity> Bombs;

    public EntityManager(Controller controller, Player player) {
        this.controller = controller;
        this.player = player;
        AllGhosts = new ArrayList<>();
        AllExplosions = new ArrayList<>();
    }

    public void addGhost(Entity e) {
        AllGhosts.add(e);
    }

    public void addExplosion(Entity e) {
        AllExplosions.add(e);
    }

    public void tick() {
        for (int i = 0; i < AllGhosts.size();) {
            Ghost e = (Ghost) AllGhosts.get(i);
            e.tick();
            if (e.getHealth() <= 0) {
                AllGhosts.remove(e);
            } else {
                i++;
            }
        }
//        for (int i = 0; i < AllExplosions.size();) {
//            Explosion e = (Explosion) AllExplosions.get(i);
//            e.tick();
//            if (e.getLifeSpan() <= 0) {
//                AllExplosions.remove(e);
//            } else {
//                i++;
//            }
//        }
        player.tick();
    }

    public void render(Graphics g) {
        for (Entity entity : AllGhosts) {
            Ghost e = (Ghost) entity;
            e.render(g);
        }
//        for (Entity entity : AllExplosions) { }
        player.render(g);
    }

    // Getters and Setters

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
}
