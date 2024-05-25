package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.tiles.Tile;
import cz.fel.cvut.pjv.view.Animation;
import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;

/**
 * Class representing a bomb entity.
 */
public class Bomb extends Entity {

    private int ttl = 250;
    private final Animation ticking;

    public Bomb (Controller controller, float x, float y) {
        super(controller, x, y, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);

        ticking = new Animation(200, Assets.bombTicking);
    }

    /**
     * Updates the bomb's state.
     */
    @Override
    public void tick() {
        ticking.tick();
    }

    /**
     * Renders the bomb.
     * @param g graphics
     */
    @Override
    public void render(Graphics g) {
        if (ttl > 0) {
            g.drawImage(ticking.getCurrentFrame(), (int)(this.x - controller.getGameCamera().getxOffset()),
                    (int)(this.y - controller.getGameCamera().getyOffset()), this.width, this.height, null);
        }
    }

    /**
     * Rounds the bomb's coordinates.
     */
    public void roundCoords(){
        int xDiff = Math.round(x / Tile.TILE_WIDTH);
        x = xDiff * Tile.TILE_WIDTH;
        int yDiff = Math.round(y / Tile.TILE_HEIGHT);
        y = yDiff * Tile.TILE_HEIGHT;
        setBounds();
    }

    /**
     * Returns the time to live of the bomb.
     * @return time to live
     */
    public int getTtl() {
        return ttl;
    }

    /**
     * Decreases the time to live of the bomb.
     */
    public void decreaseTtl() {
        ttl--;
    }

    /**
     * Explodes the bomb.
     */
    public void explode(){
        controller.getBoard().getEntityManager().addExplosion(new Explosion(controller, Assets.explosionCenter, x, y, Tile.TILE_WIDTH, Tile.TILE_HEIGHT));
        int bombStrength = controller.getBoard().getEntityManager().getPlayer().getBombStrength();

        directionExplode(bombStrength, Direction.UP);
        directionExplode(bombStrength, Direction.DOWN);
        directionExplode(bombStrength, Direction.LEFT);
        directionExplode(bombStrength, Direction.RIGHT);
    }

    /**
     * Explodes the bomb in a given direction.
     * @param bombStrength strength of the bomb
     * @param direction direction of the explosion
     */
    private void directionExplode(int bombStrength, Direction direction){
        int step = 0;
        boolean breakWall = false;
        while(bombStrength > 0){
            step++;
            int tileID = 0;
            switch (direction) {
                case LEFT ->
                    tileID = controller.getBoard().getTile((int)x / Tile.TILE_WIDTH - step, (int)y / Tile.TILE_HEIGHT).getId();
                case RIGHT ->
                    tileID = controller.getBoard().getTile((int)x / Tile.TILE_WIDTH + step, (int)y / Tile.TILE_HEIGHT).getId();
                case UP ->
                    tileID = controller.getBoard().getTile((int)x / Tile.TILE_WIDTH, (int)y / Tile.TILE_HEIGHT - step).getId();
                case DOWN ->
                    tileID = controller.getBoard().getTile((int)x / Tile.TILE_WIDTH, (int)y / Tile.TILE_HEIGHT + step).getId();
            }
            if (tileID == 0){ //tile is grass
                bombStrength--;
            } else if (tileID == 1){ //tile is HardWall
                step--;
                break;
            } else if (tileID == 2){ //tile is SoftWall
                //destroy wall - set it to grass or SpecialTile
                switch (direction) {
                    case LEFT ->
                            breakWall((int) x / Tile.TILE_WIDTH - step, (int) y / Tile.TILE_HEIGHT);
                    case RIGHT ->
                            breakWall((int) x / Tile.TILE_WIDTH + step, (int) y / Tile.TILE_HEIGHT);
                    case UP ->
                            breakWall((int) x / Tile.TILE_WIDTH, (int) y / Tile.TILE_HEIGHT - step);
                    case DOWN ->
                            breakWall((int) x / Tile.TILE_WIDTH, (int) y / Tile.TILE_HEIGHT + step);
                }
                breakWall = true;
                break;
            }
        }
        //end of left explosion placed on step coords
        switch (direction) {
            case LEFT ->
                    placeExplosionEntities(x  - (step * Tile.TILE_WIDTH), y, Direction.LEFT, step, breakWall);
            case RIGHT ->
                    placeExplosionEntities(x + (step  * Tile.TILE_WIDTH), y, Direction.RIGHT, step, breakWall);
            case UP ->
                    placeExplosionEntities(x, y - (step * Tile.TILE_WIDTH), Direction.UP, step, breakWall);
            case DOWN ->
                    placeExplosionEntities(x, y + (step * Tile.TILE_WIDTH), Direction.DOWN, step, breakWall);
        }
    }

    /**
     * Places explosion entities.
     * @param currX current x coordinate
     * @param currY current y coordinate
     * @param direction direction of the explosion
     * @param step step of the explosion
     * @param wallBreaked true if the wall was broken
     */
    private void placeExplosionEntities(float currX, float currY, Direction direction, int step, boolean wallBreaked){
        if (step > 0){
            for(int i = 1; i < step; i++){
                switch (direction) {
                    case LEFT ->
                            controller.getBoard().getEntityManager().addExplosion(new Explosion(controller, Assets.explosionHor, currX + i * Tile.TILE_WIDTH, currY, Tile.TILE_WIDTH, Tile.TILE_HEIGHT));
                    case RIGHT ->
                            controller.getBoard().getEntityManager().addExplosion(new Explosion(controller, Assets.explosionHor, currX - i * Tile.TILE_WIDTH, currY, Tile.TILE_WIDTH, Tile.TILE_HEIGHT));
                    case UP ->
                            controller.getBoard().getEntityManager().addExplosion(new Explosion(controller, Assets.explosionVert, currX, currY + i * Tile.TILE_WIDTH, Tile.TILE_WIDTH, Tile.TILE_HEIGHT));
                    case DOWN ->
                            controller.getBoard().getEntityManager().addExplosion(new Explosion(controller, Assets.explosionVert, currX, currY - i * Tile.TILE_WIDTH, Tile.TILE_WIDTH, Tile.TILE_HEIGHT));
                }
            }
            if (wallBreaked) {
                controller.getBoard().getEntityManager().addExplosion(new Explosion(controller, Assets.wallBreaking, currX, currY, Tile.TILE_WIDTH, Tile.TILE_HEIGHT, true));
            } else {
                switch (direction) {
                    case LEFT ->
                            controller.getBoard().getEntityManager().addExplosion(new Explosion(controller, Assets.exploLeft, currX, currY, Tile.TILE_WIDTH, Tile.TILE_HEIGHT));
                    case RIGHT ->
                            controller.getBoard().getEntityManager().addExplosion(new Explosion(controller, Assets.exploRight, currX, currY, Tile.TILE_WIDTH, Tile.TILE_HEIGHT));
                    case UP ->
                            controller.getBoard().getEntityManager().addExplosion(new Explosion(controller, Assets.exploTop, currX, currY, Tile.TILE_WIDTH, Tile.TILE_HEIGHT));
                    case DOWN ->
                            controller.getBoard().getEntityManager().addExplosion(new Explosion(controller, Assets.exploBot, currX, currY, Tile.TILE_WIDTH, Tile.TILE_HEIGHT));
                }
            }
        }
    }

    /**
     * Breaks a wall.
     * @param currX current x coordinate
     * @param currY current y coordinate
     */
    private void breakWall(int currX, int currY){
        if (currX == Tile.gate.getGateX() && currY == Tile.gate.getGateY()) {
            controller.getBoard().setTile(currX, currY, 6);
        } else if (currX == Tile.explosionBoost.getExplosionBoostX() && currY == Tile.explosionBoost.getExplosionBoostY()) {
            controller.getBoard().setTile(currX, currY, 3);
        } else if (currX == Tile.extraBombBoost.getExtraBombX() && currY == Tile.extraBombBoost.getExtraBombY()) {
            controller.getBoard().setTile(currX, currY, 5);
        } else if (currX == Tile.runningBoost.getRunBoostX() && currY == Tile.runningBoost.getRubBoostY()) {
            controller.getBoard().setTile(currX, currY, 4);
        } else {
            controller.getBoard().setTile(currX, currY, 0);
        }
    }
}
