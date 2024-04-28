package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Game;

import java.awt.*;

public class Ghost extends Creature {

    public Ghost(Controller controller, float x, float y) {
        super( controller, x, y, Creature.DEFAULT_CREATURE_WIDTH, Creature.DEFAULT_CREATURE_HEIGHT);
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
