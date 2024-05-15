package cz.fel.cvut.pjv.model;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.controller.input.KeyManager;
import cz.fel.cvut.pjv.model.entities.Entity;
import cz.fel.cvut.pjv.model.entities.Ghost;
import cz.fel.cvut.pjv.view.*;
import java.awt.*;
import java.awt.image.BufferStrategy;

public class Game implements Runnable{

    private GameView gameView;
    private int width, height;
    public String title;
    private Thread thread;
    private boolean running = false;
    private boolean pause;
    private double delta;
    private String path = "src/main/resources/boards/";

    private BufferStrategy bs;
    private Graphics g;

    private Board board;

    //input
    private KeyManager keyManager;

    // camera
    private GameCamera gameCamera;

    // CONTROLLER
    private Controller controller;

    // constructor
    public Game(String title, int width, int height, String path) {
        this.title = title;
        this.width = width;
        this.height = height;
        this.path += path;
        keyManager = new KeyManager();
    }

    private void init() {
        this.gameView = new GameView(title, width, height);
        gameView.getFrame().addKeyListener(keyManager);
        Assets.init();

        controller = new Controller(this);
        gameCamera = new GameCamera(controller, 0, 0);

        board = new Board(controller, path);
        controller.setBoard(board);
    }

    private void tick() {
        keyManager.tick();
        board.tick();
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

        board.render(g);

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
        delta = 0;
        long now;
        long lastTime = System.nanoTime();
        long timer = 0;
        int ticks = 0;

        while (running) {
            while (pause) {
                // Do nothing, just wait until pause becomes false
                try {
                    lastTime = System.nanoTime();
                    Thread.sleep(100);
                    keyManager.tick();
                    controller.getBoard().getEntityManager().getPlayer().getInput();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Thread was interrupted");
                }
            }
            now = System.nanoTime();
            delta += (now - lastTime) / timePerTick;
            timer += now - lastTime;
            lastTime = now;
            if (delta >= 1 && !pause) {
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

    public void setPause(boolean pause) {
        if (!this.pause && pause) {
            delta = 0; // Reset delta when unpausing the game
        }
        this.pause = pause;
        System.out.println("setting pause to " + pause);
    }

    public boolean isPause() {
        return pause;
    }
}
