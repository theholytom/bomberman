package cz.fel.cvut.pjv.model.tiles;

import cz.fel.cvut.pjv.model.Coordinates;

public abstract class Tile {

    Coordinates coordinates;
    boolean breakable;
    boolean walkable;
    boolean isBoost;
    boolean isGate;

    public void breakTile() {
    }

    public void resistMove() {
    }
}
