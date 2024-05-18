package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.tiles.Tile;
import cz.fel.cvut.pjv.view.Animation;
import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;

public class Bomb extends Entity {

    private int ttl = 250;
    private Animation ticking;

    public Bomb (Controller controller, float x, float y) {
        super(controller, x, y, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);

        ticking = new Animation(200, Assets.bombTicking);
    }


    @Override
    public void tick() {
        ticking.tick();
    }

    @Override
    public void render(Graphics g) {
        if (ttl > 0) {
            g.drawImage(ticking.getCurrentFrame(), (int)(this.x - controller.getGameCamera().getxOffset()),
                    (int)(this.y - controller.getGameCamera().getyOffset()), this.width, this.height, null);
        }
    }

    public void roundCoords(){
        int xDiff = Math.round(x / Tile.TILE_WIDTH);
        x = xDiff * Tile.TILE_WIDTH;
        int yDiff = Math.round(y / Tile.TILE_HEIGHT);
        y = yDiff * Tile.TILE_HEIGHT;
        setBounds();
    }

//    public void setBounds() {
//        bounds.x =(int) x;
//        bounds.y = (int) y;
//        bounds.width = width;
//        bounds.height = height;
//    }

    public int getTtl() {
        return ttl;
    }

    public void decreaseTtl() {
        ttl--;
    }

    public void explode(){
        controller.getBoard().getEntityManager().addExplosion(new Explosion(controller, Assets.explosionCenter, x, y, Tile.TILE_WIDTH, Tile.TILE_HEIGHT));
        int bombStrength = controller.getBoard().getEntityManager().getPlayer().getBombStrength();
        //LEFT - EXPLOSION
        //look as far as the bomb should explode
        // -> stop at first wall
        // -> if wall id == 2 -> destroy wall
        // -> if wall id == 1 -> take step back (unbreakable wall)
        leftExplode(bombStrength);
        //RIGHT - EXPLOSION
        rightExplode(bombStrength);
        //UP - EXPLOSION
        upExplode(bombStrength);
        //DOWN - EXPLOSION
        downExplode(bombStrength);
    }

    private void leftExplode(int bombStrength){
        int step = 0;
        boolean breakWall = false;
        while(bombStrength > 0){
            step++;
            int tileID = controller.getBoard().getTile((int)x / Tile.TILE_WIDTH - step, (int)y / Tile.TILE_HEIGHT).getId();
            if (tileID == 0){ //tile is grass
                bombStrength--;
            } else if (tileID == 1){ //tile is HardWall
                step--;
                break;
            } else if (tileID == 2){ //tile is SoftWall
                //destroy wall - set it to grass or SpecialTile
                breakWall((int) x / Tile.TILE_WIDTH - step, (int) y / Tile.TILE_HEIGHT);
                breakWall = true;
                break;
            }
        }
        //end of left explosion placed on step coords
        placeExplosionEntities(x  - (step * Tile.TILE_WIDTH), y, Direction.LEFT, step, breakWall);
    }

    private void rightExplode(int bombStrength){
        int step = 0;
        boolean breakWall = false;
        while(bombStrength > 0){
            step++;
            int tileID = controller.getBoard().getTile((int)x / Tile.TILE_WIDTH + step, (int)y / Tile.TILE_HEIGHT).getId();
            if (tileID == 0){ //tile is grass
                bombStrength--;
            } else if (tileID == 1){ //tile is HardWall
                step--;
                break;
            } else if (tileID == 2){ //tile is SoftWall
                //destroy wall - set it to grass or SpecialTile
                breakWall((int) x / Tile.TILE_WIDTH + step, (int) y / Tile.TILE_HEIGHT);
                breakWall = true;
                break;
            }
        }
        //end of left explosion placed on step coords
        placeExplosionEntities(x + (step  * Tile.TILE_WIDTH), y, Direction.RIGHT, step, breakWall);
    }

    private void upExplode(int bombStrength){
        int step = 0;
        boolean breakWall = false;
        while(bombStrength > 0){
            step++;
            int tileID = controller.getBoard().getTile((int)x / Tile.TILE_WIDTH, (int)y / Tile.TILE_HEIGHT - step).getId();
            if (tileID == 0){ //tile is grass
                bombStrength--;
            } else if (tileID == 1){ //tile is HardWall
                step--;
                break;
            } else if (tileID == 2){ //tile is SoftWall
                //destroy wall - set it to grass or SpecialTile
                breakWall((int) x / Tile.TILE_WIDTH, (int) y / Tile.TILE_HEIGHT - step);
                breakWall = true;
                break;
            }
        }
        //end of left explosion placed on step coords
        placeExplosionEntities(x, y - (step * Tile.TILE_WIDTH), Direction.UP, step, breakWall);
    }

    private void downExplode(int bombStrength){
        int step = 0;
        boolean breakWall = false;
        while(bombStrength > 0){
            step++;
            int tileID = controller.getBoard().getTile((int)x / Tile.TILE_WIDTH, (int)y / Tile.TILE_HEIGHT + step).getId();
            if (tileID == 0){ //tile is grass
                bombStrength--;
            } else if (tileID == 1){ //tile is HardWall
                step--;
                break;
            } else if (tileID == 2){ //tile is SoftWall
                //destroy wall - set it to grass or SpecialTile
                breakWall((int) x / Tile.TILE_WIDTH, (int) y / Tile.TILE_HEIGHT + step);
                breakWall = true;
                break;
            }
        }
        //end of left explosion placed on step coords
        placeExplosionEntities(x, y + (step * Tile.TILE_WIDTH), Direction.DOWN, step, breakWall);
    }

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
