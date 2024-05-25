package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Game;

import java.awt.*;

/**
 * Abstract class for all entities in the game.
 */
public abstract class Entity {

    protected Controller controller;

    protected float x, y;
    protected int width, height;
    protected Rectangle bounds;

    public Entity(Controller controller, float x, float y, int width, int height) {
        this.controller = controller;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;

        bounds = new Rectangle(0, 0, width, height);
    }

    /**
     * Sets the bounds of the entity.
     */
    public void setBounds() {
        bounds.x =(int) x;
        bounds.y = (int) y;
        bounds.width = width;
        bounds.height = height;
    }


    public abstract void tick();

    public abstract void render(Graphics g);

    // Getters and Setters

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public Rectangle getBounds() {
        return bounds;
    }
}
