package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;

public class Player extends Creature {
    PlayerModel playerModel;

    public Player(float x, float y) {
        super(x, y);
    }

    public void placeBomb() {
        // TODO - implement Player.placeBomb
        throw new UnsupportedOperationException();
    }

    public void walkTheGate() {
        // TODO - implement Player.walkTheGate
        throw new UnsupportedOperationException();
    }

    public void pickUpBoost() {
        // TODO - implement Player.pickUpBoost
        throw new UnsupportedOperationException();
    }

    @Override
    public void tick() {

    }

    @Override
    public void render(Graphics g) {
        g.drawImage(Assets.playerDefault, (int) x, (int) y, null);

    }
}
