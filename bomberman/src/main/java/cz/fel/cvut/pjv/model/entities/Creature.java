package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.model.tiles.Tile;

public abstract class Creature extends Entity{

    public static final int DEFAULT_HEALTH = 3;
    public static final float DEFAULT_SPEED = 1.5f;
    public static final int DEFAULT_CREATURE_WIDTH = 32;
    public static final int DEFAULT_CREATURE_HEIGHT = 32;
    public static final int PLAYER_WIDTH = 28;
    public static final int PLAYER_HEIGHT = 28;

    protected int health;
    protected float speed;
    protected float xMove, yMove;

    public Creature(Controller controller, float x, float y, int width, int height) {
        super(controller, x, y, width, height);
        health = DEFAULT_HEALTH;
        speed = DEFAULT_SPEED;
        xMove = 0;
        yMove = 0;
    }

    public void move(){
        moveX();
        moveY();
    }

    public boolean moveX(){
        if (xMove > 0){ // Moving right
            // tx = temporary x position of a tile
            int tx = (int) (x + xMove + bounds.x + bounds.width) / Tile.TILE_WIDTH;

            // if there is no collision with a tile, move (checking both top and bottom ont the right of the entity)
            if (!isCollision(tx, (int) (y + bounds.y) / Tile.TILE_HEIGHT) &&
                    !isCollision(tx, (int) (y + bounds.y + bounds.height) / Tile.TILE_HEIGHT)){
                x += xMove;
                return true;
            } else { // if there is a collision with a tile, move to the edge of the tile
                x = tx * Tile.TILE_WIDTH - bounds.x - bounds.width - 1;
                return false;
            }
        } else if (xMove < 0){ // Moving left
            int tx = (int) (x + xMove + bounds.x) / Tile.TILE_WIDTH;

            // if there is no collision with a tile, move (checking both top and bottom ont the left of the entity)
            if (!collisionWithTile(tx, (int) (y + bounds.y) / Tile.TILE_HEIGHT) &&
                    !collisionWithTile(tx, (int) (y + bounds.y + bounds.height) / Tile.TILE_HEIGHT)){
                x += xMove;
                return true;
            } else { // if there is a collision with a tile, move to the edge of the tile
                x = tx * Tile.TILE_WIDTH + Tile.TILE_WIDTH - bounds.x;
                return false;
            }
        }
        return true;
    }

    public boolean moveY(){
        if (yMove < 0) { //move up
            // ty = temporary y position of a tile
            int ty = (int) (y + yMove + bounds.y) / Tile.TILE_HEIGHT;

            // if there is no collision with a tile, move (checking both left and right on the top of the entity)
            if (!collisionWithTile((int) (x + bounds.x) / Tile.TILE_WIDTH, ty) &&
                    !collisionWithTile((int) (x + bounds.x + bounds.width) / Tile.TILE_WIDTH, ty)){
                y += yMove;
                return true;
            } else { // if there is a collision with a tile, move to the edge of the tile
                y = ty * Tile.TILE_HEIGHT + Tile.TILE_HEIGHT - bounds.y;
                return false;
            }
        } else if (yMove > 0) { //move down
            int ty = (int) (y + yMove + bounds.y + bounds.height) / Tile.TILE_HEIGHT;

            // if there is no collision with a tile, move (checking both left and right on the bottom of the entity)
            if (!collisionWithTile((int) (x + bounds.x) / Tile.TILE_WIDTH, ty) &&
                    !collisionWithTile((int) (x + bounds.x + bounds.width) / Tile.TILE_WIDTH, ty)){
                y += yMove;
                return true;
            } else { // if there is a collision with a tile, move to the edge of the tile
                y = ty * Tile.TILE_HEIGHT - bounds.y - bounds.height - 1;
                return false;
            }
        }
        return true;
    }

    protected boolean collisionWithTile(int x, int y){
        boolean collision = !(controller.getBoard().getTile(x, y).isWalkable());
        return collision;
    }

    protected boolean collisionWithBomb(int x, int y) {
        boolean collision = controller.getBoard().getEntityManager().isBomb(x, y);
        return collision;
    }

    protected boolean isCollision(int x, int y) {
        if (collisionWithTile(x, y) || collisionWithBomb(x, y)) {
            System.out.println("collision");
            return true;
        }
        return false;
    }

    // GETTERS AND SETTERS

    public int getHealth() {
        return health;
    }

    public float getSpeed() {
        return speed;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public float getxMove() {
        return xMove;
    }

    public float getyMove() {
        return yMove;
    }

    public void setxMove(float xMove) {
        this.xMove = xMove;
    }

    public void setyMove(float yMove) {
        this.yMove = yMove;
    }
}
