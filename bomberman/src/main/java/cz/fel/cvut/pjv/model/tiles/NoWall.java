package cz.fel.cvut.pjv.model.tiles;

import cz.fel.cvut.pjv.view.Assets;

import java.awt.image.BufferedImage;

/**
 * Represents a tile with no wall / grass tile.
 */
public class NoWall extends Tile {

    public NoWall(int id) {
        super(Assets.getImage(id), id);
    }

}
