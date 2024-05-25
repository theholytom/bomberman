package cz.fel.cvut.pjv.model;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.controller.input.KeyManager;
import cz.fel.cvut.pjv.view.*;
import java.awt.*;
import java.awt.image.BufferStrategy;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Main class of the game.
 */
public class Game implements Runnable{

    private GameView gameView;
    private int width, height;
    public String title;
    private Thread thread;
    private boolean running = false;
    private boolean pause = false;
    private double delta;
    private String path = "src/main/resources/boards/";

    private BufferStrategy bs;
    private Graphics g;

    private Board board;

    public static Logger LOGGER;
    public static boolean enableLogger = false;

    //input
    private KeyManager keyManager;

    // camera
    private GameCamera gameCamera;

    // CONTROLLER
    private Controller controller;

    // constructor
    public Game(String title, int width, int height, String path) {
        LOGGER = Logger.getLogger(Game.class.getName());
        this.title = title;
        this.width = width;
        this.height = height;
        this.path += path;
        keyManager = new KeyManager();
    }

    /**
     * Initialize the game.
     */
    private void init() {
        this.gameView = new GameView(title, width, height);
        gameView.getFrame().addKeyListener(keyManager);
        Assets.init();

        controller = new Controller(this);
        gameCamera = new GameCamera(controller, 0, 0);

        board = new Board(controller, path);
        controller.setBoard(board);
    }

    /**
     * Update the game.
     */
    private void tick() {
        keyManager.tick();
        board.tick();
    }

    /**
     * Render the game.
     */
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

    /**
     * Run the game.
     */
    @Override
    public void run() {
        if (!enableLogger) {
            LOGGER.setLevel(Level.OFF);
        }
        else {
            LOGGER.setLevel(Level.CONFIG);
        }
        Game.LOGGER.info("The game has started");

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
                lastTime = System.nanoTime();
                keyManager.tick();
                controller.getBoard().getEntityManager().getPlayer().getInput();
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

    /**
     * Start the thread.
     */
    public synchronized void start() {
        if (running)
            return;
        running = true;
        thread = new Thread(this);
        thread.start();
    }

    /**
     * Stop the thread.
     */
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

    // GETTERS AND SETTERS

    public KeyManager getKeyManager() {
        return keyManager;
    }

    public GameCamera getGameCamera() {
        return gameCamera;
    }

    public GameView getGameView() {
        return gameView;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setPause(boolean pause) {
        this.pause = pause;
    }

    public boolean isPause() {
        return pause;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }
}
