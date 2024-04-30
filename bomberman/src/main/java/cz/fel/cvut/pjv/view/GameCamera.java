package cz.fel.cvut.pjv.view;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.model.entities.Entity;
import cz.fel.cvut.pjv.model.tiles.Tile;

public class GameCamera {

    private Controller controller;
    private float xOffset, yOffset;

    public GameCamera(Controller controller, float xOffset, float yOffset) {
        this.controller = controller;
        this.xOffset = xOffset;
        this.yOffset = yOffset;
    }

    public void checkBlankSpace() {
        if (xOffset < 0) {
            xOffset = 0;
        } else if (xOffset > controller.getBoard().getWidth() * Tile.TILE_WIDTH - controller.getWidth()) {
            xOffset = controller.getBoard().getWidth() * Tile.TILE_WIDTH - controller.getWidth();
        }

        if (yOffset < 0) {
            yOffset = 0;
        } else if (yOffset > controller.getBoard().getHeight() * Tile.TILE_HEIGHT - controller.getHeight()) {
            yOffset = controller.getBoard().getHeight() * Tile.TILE_HEIGHT - controller.getHeight();
        }
    }

    public void centerOnEntity(Entity e) {
        xOffset = e.getX() - controller.getWidth() / 2 + e.getWidth() / 2;
        yOffset = e.getY() - controller.getHeight() / 2 + e.getHeight() / 2;
        checkBlankSpace();
    }

    public void move(float xAmt, float yAmt) {
        xOffset += xAmt;
        yOffset += yAmt;
        checkBlankSpace();
    }

    public float getxOffset() {
        return xOffset;
    }

    public void setxOffset(float xOffset) {
        this.xOffset = xOffset;
    }

    public float getyOffset() {
        return yOffset;
    }

    public void setyOffset(float yOffset) {
        this.yOffset = yOffset;
    }
}
