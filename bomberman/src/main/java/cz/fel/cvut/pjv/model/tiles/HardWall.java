package cz.fel.cvut.pjv.model.tiles;

import cz.fel.cvut.pjv.view.Assets;

import java.awt.image.BufferedImage;

public class HardWall extends Tile{


    public HardWall(int id) {
        super(Assets.hardWall, id);
    }

    @Override
    public boolean isWalkable(){
        return false;
    }
}
