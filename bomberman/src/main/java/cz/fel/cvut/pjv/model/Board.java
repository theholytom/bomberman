package cz.fel.cvut.pjv.model;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.entities.EntityManager;
import cz.fel.cvut.pjv.model.entities.Ghost;
import cz.fel.cvut.pjv.model.entities.Player;
import cz.fel.cvut.pjv.model.tiles.Tile;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Random;

/**
 * Represents a board of the game.
 */
public class Board {

    private int[][] tiles;
    private int width, height;
    private int spawnX, spawnY;
    private final Controller controller;
    private Random random;
    private Rectangle explosionBoostBounds, extraBombBounds, runBoostBounds;
    private boolean exploBoostPlaced = false;
    private boolean extraBombPlaced = false;
    private boolean runBoostPlaced = false;
    private PrintWriter w;
    private boolean gateOpened = false;
    private Rectangle gateBounds;


    // Entity manager
    private final EntityManager entityManager;

    public Board(Controller controller, String path) {
        this.controller = controller;
        entityManager = new EntityManager(controller, new Player(controller, 100, 100));

        loadBoard(path);

        entityManager.getPlayer().setX(spawnX * Tile.TILE_WIDTH);
        entityManager.getPlayer().setY(spawnY * Tile.TILE_HEIGHT);
    }

    /**
     * Updates the board.
     */
    public void tick() {
        entityManager.tick();
        if (!gateOpened) {
            tryToOpenGate();
        }
    }

    /**
     * Renders the board.
     * @param g graphics
     */
    public void render(Graphics g) {
        int xStart = Math.max(0, (int) controller.getGameCamera().getxOffset() / Tile.TILE_WIDTH);
        int xEnd = Math.min(width, (int) (controller.getGameCamera().getxOffset() + controller.getWidth()) / Tile.TILE_WIDTH + 1);
        int yStart = Math.max(0, (int) controller.getGameCamera().getyOffset() / Tile.TILE_HEIGHT);
        int yEnd = Math.min(height, (int) (controller.getGameCamera().getyOffset() + controller.getHeight()) / Tile.TILE_HEIGHT + 1);

        for (int y = yStart; y < yEnd; y++) {
            for (int x = xStart; x < xEnd; x++) {
                getTile(x, y).render(g, (int) (x * Tile.TILE_WIDTH - controller.getGameCamera().getxOffset()),
                        (int) (y * Tile.TILE_HEIGHT - controller.getGameCamera().getyOffset()));

            }
        }
        entityManager.render(g);
    }

    /**
     * Returns a tile on the board.
     * @param x x coordinate
     * @param y y coordinate
     * @return tile
     */
    public Tile getTile(int x, int y) {
        if (x < 0 || y < 0 || x >= width || y >= height) {
            return Tile.noWall;
        }

        Tile tile = Tile.tiles[tiles[x][y]];
        if (tile == null) {
            return Tile.hardWall;
        }
        return tile;
    }

    /**
     * Sets a tile on the board.
     * @param x x coordinate
     * @param y y coordinate
     * @param id id of the tile
     */
    public void setTile(int x, int y, int id) {
        if ( x > 0 || y > 0 || x < width || y < height ){
            tiles[x][y] = id;
        }
    }

    /**
     * Loads a board from a file.
     * @param path path to the file
     */
    public void loadBoard(String path) {
        random = new Random();
        String file = Utilities.loadFileAsString(path);
        String[] tokens = file.split("\\s+");
        width = Utilities.parseInt(tokens[0]);
        height = Utilities.parseInt(tokens[1]);
        spawnX = Utilities.parseInt(tokens[2]);
        spawnY = Utilities.parseInt(tokens[3]);
        entityManager.getPlayer().setHealth(Utilities.parseInt(tokens[4]));
        int numOfGhosts = Utilities.parseInt(tokens[5]);
        entityManager.getPlayer().setBombsAvailable(Utilities.parseInt(tokens[6]));
        entityManager.getPlayer().setBombStrength(Utilities.parseInt(tokens[7]));

        //board - normal tiles
        int numOfTokensBeforeBoard = 11;
        int tokenCount = numOfTokensBeforeBoard;
        tiles = new int[width][height];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                tiles[x][y] = Utilities.parseInt(tokens[(x + y * width) + numOfTokensBeforeBoard]);
                tokenCount++;
            }
        }
        placeGate();

        // special tiles
        if (Utilities.parseInt(tokens[8]) == 1) {
            placeExplosionBoost();
        }
        if (Utilities.parseInt(tokens[9]) == 1) {
            placeExtraBombBoost();
        }
        if (Utilities.parseInt(tokens[10]) == 1) {
            placeRunBoost();
        }

        // bombs and ghosts
        int ghostCount = numOfGhosts;
        for (int i = tokenCount; i < tokens.length;){
            if (ghostCount != 0){
                entityManager.addGhost(new Ghost(controller, Utilities.parseFloat(tokens[i]), Utilities.parseFloat(tokens[i + 1]),
                        Utilities.parseInt(tokens[i + 2])));
                Game.LOGGER.info("Ghost added to board on x: " + (int) Utilities.parseFloat(tokens[i])/Tile.TILE_WIDTH + ", y: " + (int) Utilities.parseFloat(tokens[i + 1])/Tile.TILE_HEIGHT);

                ghostCount--;
                i += 3;
            } else {
                entityManager.getPlayer().placeBombFromFile(Utilities.parseFloat(tokens[i]), Utilities.parseFloat(tokens[i + 1]));
                i += 2;
            }

        }
        Game.LOGGER.info("Board loaded");
    }

    /**
     * Saves a game to a file.
     * @param filename name of the file
     * @throws FileNotFoundException if the file is not found
     */
    public void saveGameToFile(String filename) throws FileNotFoundException {
        String path;
        if (filename.endsWith(".txt")) {
            path = "src/main/resources/boards/" + filename;
        } else {
            path = "src/main/resources/boards/" + filename + ".txt";
        }
        File file = new File(path);
        w = new PrintWriter(file);
        w.println(width + " " + height);
        entityManager.getPlayer().saveAndRoundPlayerCoords(w);
        w.println(entityManager.getPlayer().getHealth());
        w.println(entityManager.getGhostCount());
        w.println(entityManager.getPlayer().getBombsAvailable());
        w.println(entityManager.getPlayer().getBombStrength());
        w.println(exploBoostPlacedToInt());
        w.println(extraBombPlacedToInt());
        w.println(runBoostPlacedToInt());
        saveBoard();
        entityManager.saveGhostsAndBombs(w);

        w.close();
        Game.LOGGER.info("Game saved to file: " + path);
    }

    /**
     * Saves a board to a file.
     */
    public void saveBoard() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                // If this is the last number in the row, print it without a trailing space
                if (x == width - 1) {
                    w.print(tiles[x][y]);
                } else {
                    w.print(tiles[x][y] + " ");
                }
            }
            w.println();
        }
    }

    /**
     * Places a gate on the board.
     */
    private void placeGate() {
        int randomNumber = random.nextInt((width - 1) * (height - 1));
        int x = 0;
        while ( x < width){
            int y = 0;
            while ( y < height){
                boolean isSoftWall = tiles[x][y] == 2;
                if (isSoftWall){
                    randomNumber--;
                }
                if (randomNumber == 0){
                    Tile.gate.setGateX(x);
                    Tile.gate.setGateY(y);
                    gateBounds = new Rectangle((x * Tile.TILE_WIDTH) + 11, (y * Tile.TILE_HEIGHT) + 11, 10, 10);
                    Game.LOGGER.info("Gate placed on x: " + x + ", y: " + y);
                    return;
                }
                y++;
            }
            x++;
            if (x == width) x = 0;
        }
    }

    /**
     * Tries to open the gate.
     */
    public void tryToOpenGate() {
        if (controller.getBoard().getEntityManager().getAllGhosts().isEmpty()) {
            gateOpened = true;
            Game.LOGGER.info("Gate opened");
        }
    }

    /**
     * Places an explosion boost on the board.
     */
    private void placeExplosionBoost() {
        int randomNumber = random.nextInt((width - 1) * (height - 1));
        int x = 0;
        while ( x < width){
            int y = 0;
            while ( y < height){
                boolean isSoftWall = tiles[x][y] == 2;
                boolean conflictWithGate = Tile.gate.getGateX() == x && Tile.gate.getGateY() == y;
                if (isSoftWall && !conflictWithGate) {
                    randomNumber--;
                }
                if (randomNumber == 0){
                    Tile.explosionBoost.setExplosionBoostX(x);
                    Tile.explosionBoost.setExplosionBoostY(y);
                    explosionBoostBounds = new Rectangle(x * Tile.TILE_WIDTH, y * Tile.TILE_HEIGHT, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);
                    exploBoostPlaced = true;
                    Game.LOGGER.info("Explosion boost placed on x: " + x + ", y: " + y);
                    return;
                }
                y++;
            }
            x++;
            if (x == width) x = 0;
        }
    }

    /**
     * Places an extra bomb boost on the board.
     */
    private void placeExtraBombBoost() {
        int randomNumber = random.nextInt((width - 1) * (height - 1));
        int x = 0;
        while ( x < width){
            int y = 0;
            while ( y < height){
                boolean isSoftWall = tiles[x][y] == 2;
                boolean conflictWithGate = Tile.gate.getGateX() == x && Tile.gate.getGateY() == y;
                boolean conflictWithExploB = Tile.explosionBoost.getExplosionBoostX() == x && Tile.explosionBoost.getExplosionBoostY() == y;
                if (isSoftWall && !conflictWithExploB && !conflictWithGate){
                    randomNumber--;
                }
                if (randomNumber == 0){
                    Tile.extraBombBoost.setExtraBombX(x);
                    Tile.extraBombBoost.setExtraBombY(y);
                    extraBombBounds = new Rectangle(x * Tile.TILE_WIDTH, y * Tile.TILE_HEIGHT, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);
                    extraBombPlaced = true;
                    Game.LOGGER.info("Extra bomb boost placed on x: " + x + ", y: " + y);
                    return;
                }
                y++;
            }
            x++;
            if (x == width) x = 0;
        }
    }

    /**
     * Places a running boost on the board.
     */
    private void placeRunBoost() {
        int randomNumber = random.nextInt((width - 1) * (height - 1));
        int x = 0;
        while ( x < width){
            int y = 0;
            while ( y < height){
                boolean isSoftWall = tiles[x][y] == 2;
                boolean conflictWithGate = Tile.gate.getGateX() == x && Tile.gate.getGateY() == y;
                boolean conflictWithExploB = Tile.explosionBoost.getExplosionBoostX() == x && Tile.explosionBoost.getExplosionBoostY() == y;
                boolean conflictWithExtraB = Tile.extraBombBoost.getExtraBombX() == x && Tile.extraBombBoost.getExtraBombY() == y;
                if (isSoftWall && !conflictWithExploB && !conflictWithGate && !conflictWithExtraB){
                    randomNumber--;
                }
                if (randomNumber == 0){
                    Tile.runningBoost.setRunBoostX(x);
                    Tile.runningBoost.setRubBoostY(y);
                    runBoostBounds = new Rectangle(x * Tile.TILE_WIDTH, y * Tile.TILE_HEIGHT, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);
                    runBoostPlaced = true;
                    Game.LOGGER.info("Running boost placed on x: " + x + ", y: " + y);
                    return;
                }
                y++;
            }
            x++;
            if (x == width) x = 0;
        }
    }

    /**
     * Converts a boolean to an integer.
     * @return integer
     */
    public int exploBoostPlacedToInt() {
        if (exploBoostPlaced) {
            return 1;
        }
        return 0;
    }

    /**
     * Converts a boolean to an integer.
     * @return integer
     */
    public int extraBombPlacedToInt() {
        if (extraBombPlaced) {
            return 1;
        }
        return 0;
    }

    /**
     * Converts a boolean to an integer.
     * @return integer
     */
    public int runBoostPlacedToInt() {
        if (runBoostPlaced) {
            return 1;
        }
        return 0;
    }

    // GETTERS AND SETTERS

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public EntityManager getEntityManager() {
        return entityManager;
    }

    public Rectangle getExplosionBoostBounds() {
        return explosionBoostBounds;
    }

    public Rectangle getExtraBombBounds() {
        return extraBombBounds;
    }

    public Rectangle getRunBoostBounds() {
        return runBoostBounds;
    }

    public boolean isExploBoostPlaced() {
        return exploBoostPlaced;
    }

    public boolean isExtraBombPlaced() {
        return extraBombPlaced;
    }

    public boolean isRunBoostPlaced() {
        return runBoostPlaced;
    }

    public void setExploBoostPlaced(boolean exploBoostPlaced) {
        this.exploBoostPlaced = exploBoostPlaced;
    }

    public void setExtraBombPlaced(boolean extraBombPlaced) {
        this.extraBombPlaced = extraBombPlaced;
    }

    public void setRunBoostPlaced(boolean runBoostPlaced) {
        this.runBoostPlaced = runBoostPlaced;
    }

    public int getSpawnX() {
        return spawnX;
    }

    public int getSpawnY() {
        return spawnY;
    }

    public boolean isGateOpened() {
        return gateOpened;
    }

    public Rectangle getGateBounds() {
        return gateBounds;
    }

    public void setExtraBombBounds(Rectangle extraBombBounds) {
        this.extraBombBounds = extraBombBounds;
    }
}
