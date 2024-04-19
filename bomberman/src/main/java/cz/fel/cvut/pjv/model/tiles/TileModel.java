package cz.fel.cvut.pjv.model.tiles;

import cz.fel.cvut.pjv.model.Coordinates;

import java.io.Serializable;

public class TileModel implements Serializable {

    Coordinates coordinates;
    boolean breakable;
    boolean walkable;
    boolean isBoost;
    boolean isGate;
    boolean isBomb;
}
