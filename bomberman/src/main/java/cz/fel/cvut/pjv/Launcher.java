package cz.fel.cvut.pjv;

import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.view.GameView;

public class Launcher {

    public static void main(String[] args) {
        Game game = new Game("Bomberman", 400, 400);
        game.start();
    }
}
