package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.model.tiles.Tile;

import java.awt.*;

/**
 * Abstract class representing a creature in the game.
 */
public abstract class Creature extends Entity{

    public static final int DEFAULT_HEALTH = 1;
    public static final float DEFAULT_SPEED = 1.5f;
    public static final int DEFAULT_CREATURE_WIDTH = 32;
    public static final int DEFAULT_CREATURE_HEIGHT = 32;
    public static final int PLAYER_WIDTH = 28;
    public static final int PLAYER_HEIGHT = 28;

    private boolean ignoreBomb = false;
    private Rectangle boundsCoords;
    private boolean isAlive = true;
    private final int PLAYER_DYING = 105;
    private final int GHOST_DYING = 75;
    public int dying;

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

    /**
     * Moves the creature.
     */
    public void move(){
        moveX();
        moveY();
    }

    /**
     * Moves the creature in the x direction.
     * @return true if the creature can move, false otherwise
     */
    public boolean moveX(){

        int rightEdge = (int) (x + xMove + bounds.x + bounds.width) / Tile.TILE_WIDTH;
        int leftEdge = (int) (x + xMove + bounds.x) / Tile.TILE_WIDTH;
        int upperCorner = (int) (y + bounds.y) / Tile.TILE_HEIGHT;
        int bottomCorner = (int) (y + bounds.y + bounds.height) / Tile.TILE_HEIGHT;

        if (xMove > 0){ // Moving right
            // if there is no collision with a tile, move (checking both top and bottom ont the right of the entity)
            if (!isCollision(rightEdge, upperCorner) &&
                    !isCollision(rightEdge, bottomCorner)){
                x += xMove;
                return true;
            } else { // if there is a collision with a tile, move to the edge of the tile
                x = rightEdge * Tile.TILE_WIDTH - bounds.x - bounds.width - 1;
                return false;
            }
        } else if (xMove < 0){ // Moving left

            // if there is no collision with a tile, move (checking both top and bottom ont the left of the entity)
            if (!isCollision(leftEdge, upperCorner) &&
                    !isCollision(leftEdge, bottomCorner)){
                x += xMove;
                return true;
            } else { // if there is a collision with a tile, move to the edge of the tile
                x = leftEdge * Tile.TILE_WIDTH + Tile.TILE_WIDTH - bounds.x;
                return false;
            }
        }
        return true;
    }

    /**
     * Moves the creature in the y direction.
     * @return true if the creature can move, false otherwise
     */
    public boolean moveY(){
        if (yMove < 0) { //move up
            // ty = temporary y position of a tile
            int ty = (int) (y + yMove + bounds.y) / Tile.TILE_HEIGHT;

            // if there is no collision with a tile, move (checking both left and right on the top of the entity)
            if (!isCollision((int) (x + bounds.x) / Tile.TILE_WIDTH, ty) &&
                    !isCollision((int) (x + bounds.x + bounds.width) / Tile.TILE_WIDTH, ty)){
                y += yMove;
                return true;
            } else { // if there is a collision with a tile, move to the edge of the tile
                y = ty * Tile.TILE_HEIGHT + Tile.TILE_HEIGHT - bounds.y;
                return false;
            }
        } else if (yMove > 0) { //move down
            int ty = (int) (y + yMove + bounds.y + bounds.height) / Tile.TILE_HEIGHT;

            // if there is no collision with a tile, move (checking both left and right on the bottom of the entity)
            if (!isCollision((int) (x + bounds.x) / Tile.TILE_WIDTH, ty) &&
                    !isCollision((int) (x + bounds.x + bounds.width) / Tile.TILE_WIDTH, ty)){
                y += yMove;
                return true;
            } else { // if there is a collision with a tile, move to the edge of the tile
                y = ty * Tile.TILE_HEIGHT - bounds.y - bounds.height - 1;
                return false;
            }
        }
        return true;
    }

    /**
     * Checks if there is a collision with a tile.
     * @param x x coordinate of the tile
     * @param y y coordinate of the tile
     * @return true if there is a collision, false otherwise
     */
    protected boolean collisionWithTile(int x, int y){
        boolean collision = !(controller.getBoard().getTile(x, y).isWalkable());
        return collision;
    }

    /**
     * Checks if there is a collision with a bomb.
     * @param x x coordinate of the bomb
     * @param y y coordinate of the bomb
     * @return true if there is a collision, false otherwise
     */
    protected boolean collisionWithBomb(int x, int y) {
        boolean collision = false;
        Bomb lastPlaced = controller.getBoard().getEntityManager().getPlayer().getLastPlacedBomb();
        if (this instanceof Player) {
            if (lastPlaced != null) {
                standingOnPlacedBomb(lastPlaced);
            }
            if (!ignoreBomb) {
                collision = controller.getBoard().getEntityManager().isBomb(x * Tile.TILE_WIDTH, y * Tile.TILE_HEIGHT);
            }
        } else {
            collision = controller.getBoard().getEntityManager().isBomb(x * Tile.TILE_WIDTH, y * Tile.TILE_HEIGHT);
        }
        return collision;
    }

    /**
     * Checks if the creature is standing on a placed bomb.
     * @param bomb the bomb
     */
    public void standingOnPlacedBomb(Bomb bomb) {
        Player player = controller.getBoard().getEntityManager().getPlayer();
        player.updateRect();
        boolean condition = player.getRectangle().intersects(bomb.bounds);
        if (condition && bomb == player.getLastPlacedBomb()) {
            setIgnoreBomb(true);
        } else {
            setIgnoreBomb(false);
        }
    }

    /**
     * Checks if there is a collision with a tile or a bomb.
     * @param x x coordinate of the tile or bomb
     * @param y y coordinate of the tile or bomb
     * @return true if there is a collision, false otherwise
     */
    protected boolean isCollision(int x, int y) {
        if (collisionWithTile(x, y) || collisionWithBomb(x, y)) {
            return true;
        }
        return false;
    }

    /**
     * Rounds the creature coordinates.
     */
    public void roundCoords() {
        x = Math.round(x / Tile.TILE_WIDTH);
        y = Math.round(y / Tile.TILE_HEIGHT);
    }

    /**
     * Creates a rectangle around the creature.
     * @param creature the creature
     */
    public void createRect(Creature creature) {
        boundsCoords = new Rectangle(creature.bounds.x, creature.bounds.y, creature.bounds.width, creature.bounds.height);
    }

    /**
     * Updates the rectangle around the creature.
     */
    public void updateRect() {
        boundsCoords.x =(int) x + bounds.x;
        boundsCoords.y =(int) y + bounds.y;
    }

    public void die() {
    }

    /**
     * Sets the creature to dying state.
     */
    public void setDying() {
        if (this instanceof Player) {
            dying = PLAYER_DYING;
        } else if (this instanceof Ghost) {
            dying = GHOST_DYING;
        }
    }



    // GETTERS AND SETTERS

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public void setIgnoreBomb(boolean ignoreBomb) {
        this.ignoreBomb = ignoreBomb;
    }

    public Rectangle getRectangle() {
        return boundsCoords;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setxMove(float xMove) {
        this.xMove = xMove;
    }

    public void setyMove(float yMove) {
        this.yMove = yMove;
    }
}
