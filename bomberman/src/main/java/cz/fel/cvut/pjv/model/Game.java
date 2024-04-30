package cz.fel.cvut.pjv.model;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.controller.input.KeyManager;
import cz.fel.cvut.pjv.model.states.GameState;
import cz.fel.cvut.pjv.model.states.MenuState;
import cz.fel.cvut.pjv.model.states.SettingState;
import cz.fel.cvut.pjv.model.states.State;
import cz.fel.cvut.pjv.view.*;
import java.awt.*;
import java.awt.image.BufferStrategy;
import java.util.logging.ConsoleHandler;
import java.util.logging.Handler;

public class Game implements Runnable{

    private GameView gameView;
    private int width, height;
    public String title;
    private Thread thread;
    private boolean running = false;

    private BufferStrategy bs;
    private Graphics g;

    //input
    private KeyManager keyManager;

    // camera
    private GameCamera gameCamera;

    // STATES
    private State gameState;
    private State menuState;
    private State settingsState;

    // CONTROLLER
    private Controller controller;

    // constructor
    public Game(String title, int width, int height) {
        this.title = title;
        this.width = width;
        this.height = height;
        keyManager = new KeyManager();
    }

    private void init() {
        this.gameView = new GameView(title, width, height);
        gameView.getFrame().addKeyListener(keyManager);
        Assets.init();

        controller = new Controller(this);
        gameCamera = new GameCamera(controller, 0, 0);

        gameState = new GameState(controller);
        menuState = new MenuState(controller);
        settingsState = new SettingState(controller);
        State.setState(gameState);
    }

    private void tick() {
        keyManager.tick();
        if (State.getState() != null) {
            State.getState().tick();
        }
    }

    private void render() {
        bs = gameView.getCanvas().getBufferStrategy();
        if (bs == null) {
            gameView.getCanvas().createBufferStrategy(3);
            return;
        }
        g = bs.getDrawGraphics();
        // clear screen
        g.clearRect(0, 0, width, height);

        // draw here
        if (State.getState() != null) {
            State.getState().render(g);
        }
        // end drawing
        bs.show();
        g.dispose();
    }

    // run method for threads
    @Override
    public void run() {
        init();

        int fps = 60;
        double timePerTick = 1000000000 / fps;
        double delta = 0;
        long now;
        long lastTime = System.nanoTime();
        long timer = 0;
        int ticks = 0;

        while (running) {
            now = System.nanoTime();
            delta += (now - lastTime) / timePerTick;
            timer += now - lastTime;
            lastTime = now;
            if (delta >= 1) {
                tick();
                render();
                ticks++;
                delta--;
            }
            if (timer >= 1000000000) {
                ticks = 0;
                timer = 0;
            }
        }
        stop();
    }

    public KeyManager getKeyManager() {
        return keyManager;
    }

    public GameCamera getGameCamera() {
        return gameCamera;
    }

    // get the width of the game
    public int getWidth() {
        return width;
    }

    // get the height of the game
    public int getHeight() {
        return height;
    }

    // start the thread
    public synchronized void start() {
        if (running)
            return;
        running = true;
        thread = new Thread(this);
        thread.start();
    }

    // stop the thread
    public synchronized void stop() {
        if (!running)
            return;
        running = false;
        try {
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }


    public void startGame() {
        //TODO
    }

    public void pauseGame() {
        //TODO
    }

    public void endGame() {
        //TODO
    }

    public void saveGame() {
        //TODO
    }

    public void endLevel() {
        // TODO - implement Gate.endLevel
        throw new UnsupportedOperationException();
    }
}
