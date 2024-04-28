package cz.fel.cvut.pjv.model.states;

import cz.fel.cvut.pjv.model.Board;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.model.entities.Player;
import cz.fel.cvut.pjv.model.tiles.Tile;
import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;

public class GameState extends State{

    private Player player;
    private Board board;

    public GameState(Game game) {
        super(game);
        player = new Player(game, 100, 100);
        board = new Board(game, "src/main/resources/boards/board1.txt");
    }

    @Override
    public void tick() {
        board.tick();
        player.tick();
    }

    @Override
    public void render(Graphics g) {
        board.render(g);
        player.render(g);
    }
}
