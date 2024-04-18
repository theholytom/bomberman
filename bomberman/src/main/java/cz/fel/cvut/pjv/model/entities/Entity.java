package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.model.Coordinates;

public abstract class Entity {

    Coordinates coordinates;
    int speed;
    boolean isAlive;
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
