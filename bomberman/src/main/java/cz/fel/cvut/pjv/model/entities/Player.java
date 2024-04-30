package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.view.Animation;
import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Player extends Creature {

    // Animations
    private Animation animDown, animUp, animLeft, animRight;

    public Player(Controller controller, float x, float y) {
        super(controller, x, y, Creature.DEFAULT_CREATURE_WIDTH, Creature.DEFAULT_CREATURE_HEIGHT);

//        this.bounds.x = 0;
//        this.bounds.y = 0;
//        this.bounds.width = 32;
//        this.bounds.height = 32;
        animDown = new Animation(100, Assets.playerDown);
        animUp = new Animation(100, Assets.playerUp);
        animLeft = new Animation(100, Assets.playerLeft);
        animRight = new Animation(100, Assets.playerRight);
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
        // animations
        animDown.tick();
        animUp.tick();
        animLeft.tick();
        animRight.tick();
        // movement
        getInput();
        move();
        controller.getGameCamera().centerOnEntity(this);
    }

    public void getInput() {
        xMove = 0;
        yMove = 0;

        if (controller.getKeyManager().up) {
            yMove = -speed;
        }
        if (controller.getKeyManager().down) {
            yMove = speed;
        }
        if (controller.getKeyManager().left) {
            xMove = -speed;
        }
        if (controller.getKeyManager().right) {
            xMove = speed;
        }
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(getCurrentAnimationFrame(), (int) (x - controller.getGameCamera().getxOffset()),
                (int) (y - controller.getGameCamera().getyOffset()), width, height, null);
//        g.setColor(Color.red);
//        g.fillRect((int) (x + bounds.x - controller.getGameCamera().getxOffset()),
//                (int) (y + bounds.y - controller.getGameCamera().getyOffset()), bounds.width, bounds.height);

    }

    private BufferedImage getCurrentAnimationFrame() {
        if (xMove < 0) {
            return animLeft.getCurrentFrame();
        } else if (xMove > 0) {
            return animRight.getCurrentFrame();
        } else if (yMove < 0) {
            return animUp.getCurrentFrame();
        } else if (yMove > 0){
            return animDown.getCurrentFrame();
        } else {
            return Assets.playerDefault;
        }
    }
}
