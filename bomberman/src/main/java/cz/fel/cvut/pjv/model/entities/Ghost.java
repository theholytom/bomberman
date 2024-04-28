package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.model.Game;

import java.awt.*;

public class Ghost extends Creature {

    public Ghost(Game game, float x, float y) {
        super( game, x, y, Creature.DEFAULT_CREATURE_WIDTH, Creature.DEFAULT_CREATURE_HEIGHT);
    }

    @Override
    public void tick() {

    }

    @Override
    public void render(Graphics g) {

    }

    public void catchPlayer() {
    }
}
