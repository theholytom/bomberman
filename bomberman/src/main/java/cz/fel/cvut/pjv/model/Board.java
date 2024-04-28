package cz.fel.cvut.pjv.model;

import cz.fel.cvut.pjv.model.entities.Ghost;
import cz.fel.cvut.pjv.model.entities.Player;
import cz.fel.cvut.pjv.model.tiles.Boost;
import cz.fel.cvut.pjv.model.tiles.Gate;
import cz.fel.cvut.pjv.model.tiles.Tile;

import java.awt.*;
import java.util.List;

public class Board {

    private int[][] tiles;
    private int width, height;
    private int spawnX, spawnY;
    private Game game;

    public Board(Game game, String path) {
        this.game = game;
        loadBoard(path);
    }

    public void tick() {

    }

    public void render(Graphics g) {
        int xStart = 0;
        int xEnd = 0;
        int yStart = 0;
        int yEnd = 0;
        
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                getTile(x, y).render(g, (int) (x * Tile.TILE_WIDTH - game.getGameCamera().getxOffset()),
                        (int) (y * Tile.TILE_HEIGHT - game.getGameCamera().getyOffset()));

            }
        }
    }

    public Tile getTile(int x, int y) {
        Tile tile = Tile.tiles[tiles[x][y]];
        if (tile == null) {
            return Tile.hardWall;
        }
        return tile;
    }

    public void loadBoard(String path) {
        String file = Utilities.loadFileAsString(path);
        String[] tokens = file.split("\\s+");
        width = Utilities.parseInt(tokens[0]);
        height = Utilities.parseInt(tokens[1]);
        spawnX = Utilities.parseInt(tokens[2]);
        spawnY = Utilities.parseInt(tokens[3]);

        tiles = new int[width][height];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                tiles[x][y] = Utilities.parseInt(tokens[(x + y * width) + 4]);
            }
        }
    }

    public void openGate() {
        // TODO - implement Board.openGate
        throw new UnsupportedOperationException();
    }
}
