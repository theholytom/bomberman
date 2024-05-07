package cz.fel.cvut.pjv.model.tiles;

import cz.fel.cvut.pjv.model.entities.Bomb;
import cz.fel.cvut.pjv.model.entities.Entity;

import java.util.List;

public class Explosion {
    int range;
    int duration;
    List<Tile> tiles;
    List<Entity> entities;
    Bomb bomb;

    public void breakWall() {
        // TODO - implement Explosion.breakWall
        throw new UnsupportedOperationException();
    }

    public void kill() {
        // TODO - implement Explosion.killPlayer
        throw new UnsupportedOperationException();
    }


}
