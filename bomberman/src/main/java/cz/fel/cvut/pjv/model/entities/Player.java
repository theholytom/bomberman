package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;

public class Player extends Creature {

    PlayerModel playerModel;


    public Player(Controller controller, float x, float y) {
        super(controller, x, y, Creature.DEFAULT_CREATURE_WIDTH, Creature.DEFAULT_CREATURE_HEIGHT);

//        this.bounds.x = 0;
//        this.bounds.y = 0;
//        this.bounds.width = 32;
//        this.bounds.height = 32;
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
        g.drawImage(Assets.playerDefault, (int) (x - controller.getGameCamera().getxOffset()),
                (int) (y - controller.getGameCamera().getyOffset()), width, height, null);
//        g.setColor(Color.red);
//        g.fillRect((int) (x + bounds.x - controller.getGameCamera().getxOffset()),
//                (int) (y + bounds.y - controller.getGameCamera().getyOffset()), bounds.width, bounds.height);

    }
}
