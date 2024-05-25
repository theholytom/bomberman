package cz.fel.cvut.pjv;

import cz.fel.cvut.pjv.view.MainMenu;

/**
 * Main class of the game.
 */
public class Launcher {

    /**
     * Main method of the game.
     * @param args arguments of the main method
     */
    public static void main(String[] args) {
        MainMenu menu = new MainMenu("Bomberman", 600, 350);
    }
}