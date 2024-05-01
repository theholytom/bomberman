package cz.fel.cvut.pjv.model.tiles;

import cz.fel.cvut.pjv.view.Assets;

public class SoftWall extends Tile{

    public SoftWall(int id) {
        super(Assets.softWall, id);
    }

    @Override
    public boolean isWalkable(){
        return false;
    }
}
