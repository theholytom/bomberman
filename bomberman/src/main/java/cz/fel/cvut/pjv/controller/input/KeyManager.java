package cz.fel.cvut.pjv.controller.input;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyManager implements KeyListener {

    private boolean[] keys;
    public boolean up, down, left, right, bomb, pause, quit, save;

    public KeyManager() {
        keys = new boolean[256];

    }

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

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        keys[e.getKeyCode()] = true;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        keys[e.getKeyCode()] = false;
    }
}