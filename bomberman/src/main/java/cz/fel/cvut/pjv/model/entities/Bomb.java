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
        // bounds?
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
        int roundX =(int) x % Tile.TILE_WIDTH;
        if (roundX <= Tile.TILE_WIDTH / 2){
            x -= roundX;
        } else {
            x += (Tile.TILE_WIDTH - roundX);
        }
        int roundY =(int) y % Tile.TILE_HEIGHT;
        if (roundY <= Tile.TILE_HEIGHT / 2){
            y -= roundY;
        } else {
            y += (Tile.TILE_HEIGHT - roundY);
        }

    }

    public int getTtl() {
        return ttl;
    }

    public boolean isWalkable() {
        return false;
    }
}
