package cz.fel.cvut.pjv.model.tiles;

import cz.fel.cvut.pjv.view.Assets;

import java.awt.image.BufferedImage;

/**
 * Represents an extra bomb boost tile.
 */
public class ExtraBombBoost extends Tile{


    public ExtraBombBoost(int id) {
        super(Assets.getImage(id), id);
    }
}
