package cz.fel.cvut.pjv.model;

import cz.fel.cvut.pjv.model.entities.Ghost;
import cz.fel.cvut.pjv.model.entities.Player;
import cz.fel.cvut.pjv.model.tiles.Boost;
import cz.fel.cvut.pjv.model.tiles.Gate;
import cz.fel.cvut.pjv.model.tiles.SoftWall;

import java.util.List;

public class Board {
    Player player;
    List<Ghost> ghosts;
    List<Boost> boosts;
    int width;
    int height;
    List<SoftWall> softWalls;
    Gate gate;

    public void openGate() {
        // TODO - implement Board.openGate
        throw new UnsupportedOperationException();
    }
}
