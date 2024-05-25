package cz.fel.cvut.pjv.controller.input;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Class for managing the keys.
 */
public class KeyManager implements KeyListener {

    private final boolean[] keys;
    private boolean up, down, left, right, bomb, pause, quit, save;

    public KeyManager() {
        keys = new boolean[256];

    }

    /**
     * Method for updating the keys.
     */
    public void tick() {
        up = keys[KeyEvent.VK_W];
        down = keys[KeyEvent.VK_S];
        left = keys[KeyEvent.VK_A];
        right = keys[KeyEvent.VK_D];
        bomb = keys[KeyEvent.VK_SPACE];
        pause = keys[KeyEvent.VK_P];
        quit = keys[KeyEvent.VK_ESCAPE];
        save = keys[KeyEvent.VK_U];
    }

    /**
     * Method for handling the key typed event.
     * @param e event
     */
    @Override
    public void keyTyped(KeyEvent e) {
    }

    /**
     * Method for handling the key pressed event.
     * @param e event
     */
    @Override
    public void keyPressed(KeyEvent e) {
        keys[e.getKeyCode()] = true;
    }

    /**
     * Method for handling the key released event.
     * @param e event
     */
    @Override
    public void keyReleased(KeyEvent e) {
        keys[e.getKeyCode()] = false;
    }

    // GETTERS

    public boolean isUp() {
        return up;
    }

    public boolean isDown() {
        return down;
    }

    public boolean isLeft() {
        return left;
    }

    public boolean isRight() {
        return right;
    }

    public boolean isBomb() {
        return bomb;
    }

    public boolean isPause() {
        return pause;
    }

    public boolean isQuit() {
        return quit;
    }

    public boolean isSave() {
        return save;
    }

    public void setBomb(boolean bomb) {
        this.bomb = bomb;
    }
}