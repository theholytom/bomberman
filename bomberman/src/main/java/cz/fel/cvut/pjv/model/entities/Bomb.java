package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.tiles.Tile;
import cz.fel.cvut.pjv.view.Animation;
import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;

public class Bomb extends Entity {

    int ttl;
    boolean walkthrough;
    private Animation ticking;

    public Bomb (Controller controller, float x, float y, int width, int height) {
        super(controller, x, y, width, height);
        ticking = new Animation(100, Assets.bombTicking);
        // bounds?
    }


    @Override
    public void tick() {
        ticking.tick();
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(ticking.getCurrentFrame(), (int)(this.x - controller.getGameCamera().getxOffset()), (int)(this.y - controller.getGameCamera().getyOffset()), this.width, this.height, null);
    }
}
