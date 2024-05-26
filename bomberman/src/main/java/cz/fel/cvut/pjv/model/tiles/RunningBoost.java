package cz.fel.cvut.pjv.model.tiles;

import cz.fel.cvut.pjv.view.Assets;

import java.awt.image.BufferedImage;

/**
 * Represents a running boost tile.
 */
public class RunningBoost extends Tile{


    public RunningBoost(int id) {
        super(Assets.getImage(id), id);
    }
}
