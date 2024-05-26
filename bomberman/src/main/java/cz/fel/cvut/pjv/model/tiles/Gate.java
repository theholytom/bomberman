package cz.fel.cvut.pjv.model.tiles;

import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Represents a gate tile.
 */
public class Gate extends Tile {

    public Gate(int id) {
        super(Assets.getImage(id), id);

    }


}
