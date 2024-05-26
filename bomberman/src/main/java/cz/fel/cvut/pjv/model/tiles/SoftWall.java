package cz.fel.cvut.pjv.model.tiles;

import cz.fel.cvut.pjv.view.Assets;

/**
 * Represents a soft wall tile.
 */
public class SoftWall extends Tile{

    public SoftWall(int id) {
        super(Assets.getImage(id), id);
    }

    /**
     * @return false, because player can't walk through the soft wall.
     */
    @Override
    public boolean isWalkable(){
        return false;
    }
}
