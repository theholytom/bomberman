package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.view.Animation;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Explosion extends Entity {

    private int duration = 60;
    private Animation explosion;
    private boolean breakWall;

    public Explosion(Controller controller, BufferedImage[] asset, float x, float y, int width, int height) {
        super(controller, x, y, width, height);

        this.explosion = new Animation(10, asset);
    }

    public Explosion(Controller controller, BufferedImage[] asset, float x, float y, int width, int height, boolean wallBreaker) {
        super(controller, x, y, width, height);
        this.breakWall = wallBreaker;
        //Animations
        this.explosion = new Animation(100, asset);
    }


    public void kill() {
        // TODO - implement Explosion.killPlayer
        throw new UnsupportedOperationException();
    }


    @Override
    public void tick() {
        duration--;
        if (duration % 10 == 0 && duration != 0){
            explosion.tick();
        }
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(explosion.getCurrentFrame(), (int)(this.x - controller.getGameCamera().getxOffset()),
                (int)(this.y - controller.getGameCamera().getyOffset()), this.width, this.height,null);

    }

    public int getDuration() {
        return duration;
    }
}
