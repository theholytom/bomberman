package cz.fel.cvut.pjv.model;

import cz.fel.cvut.pjv.model.entities.CoolStuff;
import cz.fel.cvut.pjv.model.entities.Ghost;
import cz.fel.cvut.pjv.model.entities.Player;
import cz.fel.cvut.pjv.model.tiles.Boost;
import cz.fel.cvut.pjv.model.tiles.Gate;
import cz.fel.cvut.pjv.model.tiles.SoftWall;
import cz.fel.cvut.pjv.model.tiles.Tile;

import java.util.List;

public class Board {
    Player player;
    List<Ghost> ghosts;
    List<Boost> boosts;
    int width;
    int height;
    List<Tile> walls;
    Gate gate;

    List<CoolStuff> coolStuff;

    public void openGate() {
        // TODO - implement Board.openGate
        throw new UnsupportedOperationException();
    }
}
