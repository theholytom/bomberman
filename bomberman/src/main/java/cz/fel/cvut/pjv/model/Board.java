package cz.fel.cvut.pjv.model;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.entities.EntityManager;
import cz.fel.cvut.pjv.model.entities.Ghost;
import cz.fel.cvut.pjv.model.entities.Player;
import cz.fel.cvut.pjv.model.tiles.Tile;

import java.awt.*;

public class Board {

    private int[][] tiles;
    private int width, height;
    private int spawnX, spawnY;
    private Controller controller;
    private int numOfGhosts;

    // Entity manager
    private EntityManager entityManager;

    public Board(Controller controller, String path) {
        this.controller = controller;
        entityManager = new EntityManager(controller, new Player(controller, 100, 100));
//        entityManager.addGhost(new Ghost(controller, 9 * Tile.TILE_WIDTH, 13 * Tile.TILE_HEIGHT, 3));
//        entityManager.addGhost(new Ghost(controller, 3 * Tile.TILE_WIDTH, 7 * Tile.TILE_HEIGHT, 2));
//        entityManager.addGhost(new Ghost(controller, 3 * Tile.TILE_WIDTH, 3 * Tile.TILE_HEIGHT, 1));

        loadBoard(path);

        entityManager.getPlayer().setX(spawnX * Tile.TILE_WIDTH);
        entityManager.getPlayer().setY(spawnY * Tile.TILE_HEIGHT);
    }

    public void tick() {
        entityManager.tick();
    }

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

    public void setTile(int x, int y, int id) {
        if ( x > 0 || y > 0 || x < width || y < height ){
            tiles[x][y] = id;
        }
    }

    public void loadBoard(String path) {
        String file = Utilities.loadFileAsString(path);
        String[] tokens = file.split("\\s+");
        width = Utilities.parseInt(tokens[0]);
        height = Utilities.parseInt(tokens[1]);
        spawnX = Utilities.parseInt(tokens[2]);
        spawnY = Utilities.parseInt(tokens[3]);
        entityManager.getPlayer().setHealth(Utilities.parseInt(tokens[4]));
        numOfGhosts = Utilities.parseInt(tokens[5]);
        entityManager.getPlayer().setBombsAvailable(Utilities.parseInt(tokens[6]));
        entityManager.getPlayer().setBombStrength(Utilities.parseInt(tokens[7]));
        if (Utilities.parseInt(tokens[8]) == 0)
            placeExplosionBoost();
        if (Utilities.parseInt(tokens[9]) == 0)
            placeExtraBombBoost();
        if (Utilities.parseInt(tokens[10]) == 0)
            placeRunBoost();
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

        int ghostCount = numOfGhosts;
        for (int i = tokenCount; i < tokens.length;){
            if (ghostCount != 0){
                entityManager.addGhost(new Ghost(controller, Utilities.parseFloat(tokens[i]), Utilities.parseFloat(tokens[i + 1]),
                        Utilities.parseInt(tokens[i + 2])));

                ghostCount--;
                i += 3;
            } else {
                entityManager.getPlayer().placeBombFromFile(Utilities.parseFloat(tokens[i]), Utilities.parseFloat(tokens[i + 1]));
                i += 2;
            }

        }

    }

    private void placeGate() {

    }

    private void placeExplosionBoost() {

    }

    private void placeExtraBombBoost() {

    }

    private void placeRunBoost() {

    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public EntityManager getEntityManager() {
        return entityManager;
    }
}
