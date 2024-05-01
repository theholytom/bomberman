package cz.fel.cvut.pjv.model.tiles;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Tile {

    // STATIC
    public static Tile[] tiles = new Tile[256];
    public static Tile noWall = new NoWall(0);
    public static Tile hardWall = new HardWall(1);
    public static Tile softWall = new SoftWall(2);

    // CLASS
    protected BufferedImage texture;
    protected final int id;
    public static final int TILE_WIDTH = 32, TILE_HEIGHT = 32;

    public Tile(BufferedImage texture, int id){
        this.texture = texture;
        this.id = id;

        tiles[id] = this;
    }

    public int getId(){
        return id;
    }

    public void render(Graphics g, int x, int y){
        g.drawImage(texture, x, y, TILE_WIDTH, TILE_HEIGHT, null);
    }

    public void tick(){
    }

    public boolean isWalkable(){
        return true;
    }
}
