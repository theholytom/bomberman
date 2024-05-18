package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.tiles.Tile;
import cz.fel.cvut.pjv.view.Animation;
import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;

public class Ghost extends Creature {

    private boolean lookingForChangeOfDirection; //state
    private int bounceCounter = 0;
    private Animation anim, dyingAnim;
    private int id;

    public Ghost(Controller controller, float x, float y, int id) {
        super( controller, x, y, Creature.DEFAULT_CREATURE_WIDTH, Creature.DEFAULT_CREATURE_HEIGHT);

        setDying();

        if (id == 1) {
            anim = new Animation(300, Assets.ghost1move);
            dyingAnim = new Animation(100, Assets.redGhostDying);
            this.setSpeed(1f);
        } else if (id == 2) {
            anim = new Animation(90, Assets.ghost2move);
            dyingAnim = new Animation(100, Assets.blueGhostDying);
            this.setSpeed(2f);
        } else if (id == 3) {
            anim = new Animation(250, Assets.ghost3move);
            dyingAnim = new Animation(100, Assets.purpleGhostDying);
            this.setSpeed(1.5f);
        }

        this.id = id;
        this.bounds.x = 1;
        this.bounds.y = 1;
        this.bounds.width = 30;
        this.bounds.height = 30;
        createRect(this);
        lookingForChangeOfDirection = false;
        xMove = speed;
        yMove = 0;
    }

    @Override
    public void tick() {
        anim.tick();

        if (!this.isAlive()) {
            dying--;
            if (dying == 0) {
                die();
            }
            if (dying % 15 == 0) {
                dyingAnim.tick();
            }
        }

        getMove();
    }

    private void lookForWalkableTilesInDifferentDirection(){
        if (x % 32 == 0 && y % 32 == 0){
            //ghost is standing in the middle of tile
            if (xMove != 0){ //ghost is walking horizontally
                //first look if he can go up
                Tile tile = controller.getBoard().getTile((int) x / Tile.TILE_WIDTH, (int) y / Tile.TILE_HEIGHT - 1);
                if (tile.getId() == 0){
                    xMove = 0;
                    yMove = -speed;
                    bounceCounter = 0;
                    lookingForChangeOfDirection = false;
                } else {
                    //look if he can go down
                    tile = controller.getBoard().getTile((int) x / Tile.TILE_WIDTH, (int) y / Tile.TILE_HEIGHT + 1);
                    if (tile.getId() == 0){
                        xMove = 0;
                        yMove = speed;
                        bounceCounter = 0;
                        lookingForChangeOfDirection = false;
                    }
                }
            } else if (yMove != 0){ //ghost is walking vertically
                //first look if he can go left
                Tile tile = controller.getBoard().getTile((int) x / Tile.TILE_WIDTH - 1, (int) y / Tile.TILE_HEIGHT);
                if (tile.getId() == 0){
                    xMove = -speed;
                    yMove = 0;
                    bounceCounter = 0;
                    lookingForChangeOfDirection = false;
                } else {
                    //look if he can go right
                    tile = controller.getBoard().getTile((int) x / Tile.TILE_WIDTH + 1, (int) y / Tile.TILE_HEIGHT);
                    if (tile.getId() == 0){
                        xMove = speed;
                        yMove = 0;
                        bounceCounter = 0;
                        lookingForChangeOfDirection = false;
                    }
                }
            }
        }
    }
    private void moveHorizontally(){
        float oldXm = xMove;
        if (!checkCollisionWithBomb(xMove,yMove)){
            //bomb not there, try to move there
            if (!moveX()){
                //collision with detected
                if (xMove > 0)
                    //bounce
                    xMove = -speed;
                else
                    xMove = speed;
                if (oldXm != xMove)
                    bounceCounter++;
                if (bounceCounter == 4){
                    lookingForChangeOfDirection = true;
                }
            }
        } else {
            //collide with bomb -> bounce
            xMove = - xMove;
        }
    }
    private void moveVertically(){
        float oldYm = yMove;
        if (!checkCollisionWithBomb(xMove,yMove)){
            //bomb not there, try to move there
            if (!moveY()){
                //collision with tile detected
                if (yMove > 0)
                    yMove = -speed;
                else
                    yMove = speed;
                if (oldYm != yMove)
                    bounceCounter++;
                if (bounceCounter == 4){
                    lookingForChangeOfDirection = true;
                }
            }
        } else {
            //collide with bomb -> bounce
            yMove = -yMove;
        }
    }
    private void getMove(){
        if (!this.isAlive()) {
            xMove = 0;
            yMove = 0;
        } else {
            if (lookingForChangeOfDirection){ //ghost wants to change direction of movement
                lookForWalkableTilesInDifferentDirection();
            }
            moveHorizontally();
            moveVertically();
        }
    }

    private boolean checkCollisionWithBomb(float xOff, float yOff){
//        for ( Bomb b : controller.getBoard().getEntitiesManager().getPlayer().getBombs() ){
//            if (b.getCollisionBox(0f,0f).intersects(getCollisionBox(xOff, yOff))){
//                return true;
//            }
//        }
        return false;
    }

    @Override
    public void render(Graphics g) {
        if (!this.isAlive()) {
            g.drawImage(dyingAnim.getCurrentFrame(), (int)(this.x - controller.getGameCamera().getxOffset()), (int)(this.y - controller.getGameCamera().getyOffset()), this.width, this.height, null);
        } else {
            g.drawImage(anim.getCurrentFrame(), (int)(this.x - controller.getGameCamera().getxOffset()), (int)(this.y - controller.getGameCamera().getyOffset()), this.width, this.height, null);
        }
    }

    @Override
    public void die() {
        if (getHealth() == 1) {
            controller.getBoard().getEntityManager().getAllGhosts().remove(this);
        }
    }

    public int getID() {
        return id;
    }
}
