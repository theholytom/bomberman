package cz.fel.cvut.pjv.model.tiles;

import cz.fel.cvut.pjv.view.Assets;

import java.awt.image.BufferedImage;

/**
 * Represents a hard wall tile.
 */
public class HardWall extends Tile{


    public HardWall(int id) {
        super(Assets.getImage(id), id);
    }

    /**
     * @return true if the tile is walkable, false otherwise
     */
    @Override
    public boolean isWalkable(){
        return false;
    }
}
