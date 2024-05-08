package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.tiles.Tile;
import cz.fel.cvut.pjv.view.Animation;
import cz.fel.cvut.pjv.view.Assets;

import java.awt.*;

public class Bomb extends Entity {

    int ttl = 180;
    private Animation ticking;

    public Bomb (Controller controller, float x, float y, int width, int height) {
        super(controller, x, y, width, height);

        ticking = new Animation(200, Assets.bombTicking);
        // bounds
        bounds.x = (int) x;
        bounds.y = (int) y;
        bounds.width = width;
        bounds.height = height;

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
//        if (xDiff <= Tile.TILE_WIDTH / 2){
//            x -= xDiff;
//        } else {
//            x += (Tile.TILE_WIDTH - xDiff);
//        }
//        int yDiff =(int) y % Tile.TILE_HEIGHT;
//        if (yDiff <= Tile.TILE_HEIGHT / 2){
//            y -= yDiff;
//        } else {
//            y += (Tile.TILE_HEIGHT - yDiff);
//
//        }
        System.out.println(x + " " + y);

    }

    public int getTtl() {
        return ttl;
    }

    public boolean isWalkable() {
        return false;
    }
}
