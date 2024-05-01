package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.model.tiles.Bomb;
import cz.fel.cvut.pjv.model.tiles.Tile;
import cz.fel.cvut.pjv.view.Animation;
import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;

public class Ghost extends Creature {

    private boolean lookingForChangeOfDirection; //state
    private int bounceCounter = 0;
    private Animation anim;

    public Ghost(Controller controller, float x, float y) {
        super( controller, x, y, Creature.DEFAULT_CREATURE_WIDTH, Creature.DEFAULT_CREATURE_HEIGHT);

        this.bounds.x = 1;
        this.bounds.y = 1;
        this.bounds.width = 30;
        this.bounds.height = 30;
        lookingForChangeOfDirection = false;
        xMove = speed;
        yMove = 0;
        anim = new Animation(200, Assets.ghost1move);
    }

    public Ghost(Controller controller, float x, float y, float xmove, float ymove) {
        super(controller, x, y, DEFAULT_CREATURE_WIDTH, DEFAULT_CREATURE_HEIGHT);
        this.setSpeed(1f);
        bounds.x = 1;
        bounds.y = 1;
        bounds.width = 30;
        bounds.height = 30;
        lookingForChangeOfDirection = false;
        xMove = xmove;
        yMove = ymove;

        anim = new Animation(300, Assets.ghost3move);
    }

    @Override
    public void tick() {
        anim.tick();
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
        if (lookingForChangeOfDirection){ //ghost wants to change direction of movement
            lookForWalkableTilesInDifferentDirection();
        }
        moveHorizontally();
        moveVertically();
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
        g.drawImage(anim.getCurrentFrame(), (int)(this.x - controller.getGameCamera().getxOffset()), (int)(this.y - controller.getGameCamera().getyOffset()), this.width, this.height, null);
    }

    public void catchPlayer() {
    }
}
