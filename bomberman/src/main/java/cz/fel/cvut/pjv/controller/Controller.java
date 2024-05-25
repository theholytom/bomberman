package cz.fel.cvut.pjv.controller;

import cz.fel.cvut.pjv.controller.input.KeyManager;
import cz.fel.cvut.pjv.model.Board;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.view.GameCamera;

/**
 * Controller class is responsible for the game logic.
 */
public class Controller {

    private final Game game;
    private Board board;

    public Controller(Game game) {
        this.game = game;
    }

    // Getters and setters

    public int getWidth() {
        return game.getWidth();
    }

    public int getHeight() {
        return game.getHeight();
    }

    public KeyManager getKeyManager() {
        return game.getKeyManager();
    }

    public GameCamera getGameCamera() {
        return game.getGameCamera();
    }

    public Game getGame() {
        return game;
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }
}
