package cz.fel.cvut.pjv.model.states;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Board;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.model.entities.Player;
import cz.fel.cvut.pjv.model.tiles.Tile;
import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;

public class GameState extends State{

    private Player player;
    private Board board;

    public GameState(Controller controller) {
        super(controller);
        board = new Board(controller, "src/main/resources/boards/board1.txt");
        controller.setBoard(board);
        player = new Player(controller, 100, 100);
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
