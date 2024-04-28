package cz.fel.cvut.pjv.model.states;

import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.model.entities.Player;
import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;

public class GameState extends State{

    private Player player;

    public GameState(Game game) {
        super(game);
        player = new Player(game, 100, 100);
    }

    @Override
    public void tick() {
        player.tick();
    }

    @Override
    public void render(Graphics g) {
        player.render(g);
    }
}
