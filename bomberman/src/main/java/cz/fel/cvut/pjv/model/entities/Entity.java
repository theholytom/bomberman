package cz.fel.cvut.pjv.model.entities;

import java.awt.*;

public abstract class Entity {

    protected float x, y;

    public Entity(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public abstract void tick();

    public abstract void render(Graphics g);




    EntityModel entityModel;
    String status;

    public void cutTheCorners() {
    }

    public void moveUp() {
    }

    public void moveDown() {
    }

    public void moveLeft() {
    }

    public void moveRight() {
    }

    public void die() {
    }
}
