package cz.fel.cvut.pjv.model.tiles;

import cz.fel.cvut.pjv.view.Assets;

import java.awt.image.BufferedImage;

public class Gate extends Tile {

    private boolean isOpen = false;


    public Gate(int id) {
        super(Assets.gate, id);
    }

    public void ExplosionContact() {
        // TODO - implement Gate.gateContact
        throw new UnsupportedOperationException();
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }
}
