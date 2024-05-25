package cz.fel.cvut.pjv.model.tiles;

import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Represents a tile.
 */
public class Tile {

    // SPECIAL TILES
    private int gateX, gateY;
    private int runBoostX, rubBoostY;
    private int explosionBoostX, explosionBoostY;
    private int extraBombX, extraBombY;

    // STATIC
    public static Tile[] tiles = new Tile[256];
    public static Tile noWall = new NoWall(0);
    public static Tile hardWall = new HardWall(1);
    public static Tile softWall = new SoftWall(2);
    public static Tile explosionBoost = new ExplosionBoost(3);
    public static Tile runningBoost = new RunningBoost(4);
    public static Tile extraBombBoost = new ExtraBombBoost(5);
    public static Tile gate = new Gate(6);

    // CLASS
    protected BufferedImage texture;
    protected final int id;
    public static final int TILE_WIDTH = 32, TILE_HEIGHT = 32;

    public Tile(BufferedImage texture, int id){
        this.texture = texture;
        this.id = id;

        tiles[id] = this;
    }

    public void render(Graphics g, int x, int y){
        g.drawImage(texture, x, y, TILE_WIDTH, TILE_HEIGHT, null);
    }

    // GETTERS AND SETTERS

    public int getId(){
        return id;
    }

    public boolean isWalkable(){
        return true;
    }

    public void setGateX(int gateX) {
        this.gateX = gateX;
    }

    public void setGateY(int gateY) {
        this.gateY = gateY;
    }

    public void setRunBoostX(int runBoostX) {
        this.runBoostX = runBoostX;
    }

    public void setRubBoostY(int rubBoostY) {
        this.rubBoostY = rubBoostY;
    }

    public void setExplosionBoostX(int explosionBoostX) {
        this.explosionBoostX = explosionBoostX;
    }

    public void setExplosionBoostY(int explosionBoostY) {
        this.explosionBoostY = explosionBoostY;
    }

    public void setExtraBombX(int extraBombX) {
        this.extraBombX = extraBombX;
    }

    public void setExtraBombY(int extraBombY) {
        this.extraBombY = extraBombY;
    }

    public int getGateX() {
        return gateX;
    }

    public int getGateY() {
        return gateY;
    }

    public int getRunBoostX() {
        return runBoostX;
    }

    public int getRunBoostY() {
        return rubBoostY;
    }

    public int getExplosionBoostX() {
        return explosionBoostX;
    }

    public int getExplosionBoostY() {
        return explosionBoostY;
    }

    public int getExtraBombX() {
        return extraBombX;
    }

    public int getExtraBombY() {
        return extraBombY;
    }
}
