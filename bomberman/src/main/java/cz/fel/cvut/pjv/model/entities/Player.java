package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;

public class Player extends Creature {

    PlayerModel playerModel;


    public Player(Game game, float x, float y) {
        super(game, x, y, Creature.DEFAULT_CREATURE_WIDTH, Creature.DEFAULT_CREATURE_HEIGHT);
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
        game.getGameCamera().centerOnEntity(this);
    }

    public void getInput() {
        xMove = 0;
        yMove = 0;

        if (game.getKeyManager().up) {
            yMove = -speed;
        }
        if (game.getKeyManager().down) {
            yMove = speed;
        }
        if (game.getKeyManager().left) {
            xMove = -speed;
        }
        if (game.getKeyManager().right) {
            xMove = speed;
        }
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(Assets.playerDefault, (int) (x - game.getGameCamera().getxOffset()), (int) (y - game.getGameCamera().getyOffset()), width, height, null);

    }
}
