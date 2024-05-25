package cz.fel.cvut.pjv.view;

import cz.fel.cvut.pjv.model.tiles.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Loads and stores all assets.
 */
public class Assets {

    private static final int width = 16, height = 16;
    public static BufferedImage playerDefault, hardWall, noWall, softWall, softWallDestroyed1,
            softWallDestroyed2, softWallDestroyed3, softWallDestroyed4, softWallDestroyed5, softWallDestroyed6,
            bombDefault, bombBigger, bombSmaller, gateSmall, gate, playerDown1, playerDown3, playerUp1, playerUp2,
            playerUp3, playerLeft1, playerLeft2, playerLeft3, playerRight1, playerRight2, playerRight3, ghost1a, ghost1b, ghost1c,
            ghost2a, ghost2b, ghost2c, ghost3a, ghost3b, ghost3c, explosionVert1, explosionVert2, explosionVert3, explosionVert4,
            explosionHor1, explosionHor2, explosionHor3, explosionHor4, explosionCenter1, explosionCenter2, explosionCenter3,
            explosionCenter4, exploTop1, exploTop2, exploTop3, exploTop4, exploBot1, exploBot2, exploBot3, exploBot4, exploLeft1,
            exploLeft2, exploLeft3, exploLeft4, exploRight1, exploRight2, exploRight3, exploRight4, explosionBoost, runningBoost,
            extraBomb, playerDying1, playerDying2, playerDying3, playerDying4, playerDying5, playerDying6, playerDying7,
            redGhostDying1, redGhostDying2, redGhostDying3, redGhostDying4, redGhostDying5, blueGhostDying1, blueGhostDying2,
            blueGhostDying3, blueGhostDying4, blueGhostDying5, purpleGhostDying1, purpleGhostDying2, purpleGhostDying3, purpleGhostDying4,
            purpleGhostDying5;
    public static BufferedImage[] playerDown, playerUp, playerLeft, playerRight, ghost1move, ghost2move, ghost3move,
            bombTicking, wallBreaking, explosionVert, explosionHor, explosionCenter, exploTop, exploBot, exploLeft,
            exploRight, playerDying, redGhostDying, blueGhostDying, purpleGhostDying;

    private Assets() {
    }

    /**
     * Initializes all assets.
     */
    public static void init() {
        SpriteSheet sheet = new SpriteSheet(ImageLoader.loadImage("/textures/sprites.png"));
        SpriteSheet noB = new SpriteSheet(ImageLoader.loadImage("/textures/noBackground.png"));

        playerDown = new BufferedImage[4];
        playerUp = new BufferedImage[4];
        playerLeft = new BufferedImage[4];
        playerRight = new BufferedImage[4];
        ghost1move = new BufferedImage[4];
        ghost2move = new BufferedImage[4];
        ghost3move = new BufferedImage[4];
        bombTicking = new BufferedImage[4];
        wallBreaking = new BufferedImage[6];
        explosionCenter = new BufferedImage[6];
        explosionHor = new BufferedImage[6];
        explosionVert = new BufferedImage[6];
        exploBot = new BufferedImage[6];
        exploTop = new BufferedImage[6];
        exploLeft = new BufferedImage[6];
        exploRight = new BufferedImage[6];
        playerDying = new BufferedImage[7];
        redGhostDying = new BufferedImage[5];
        blueGhostDying = new BufferedImage[5];
        purpleGhostDying = new BufferedImage[5];

        playerDefault = noB.crop((4 * width), 0, width, height);
        playerDown1 = noB.crop(3 * width, 0, width, height);
        playerDown3 = noB.crop(5 * width, 0, width, height);
        playerUp1 = noB.crop(3 * width, height, width, height);
        playerUp2 = noB.crop(4 * width, height, width, height);
        playerUp3 = noB.crop(5 * width, height, width, height);
        playerLeft1 = noB.crop(0, 0, width, height);
        playerLeft2 = noB.crop(width, 0, width, height);
        playerLeft3 = noB.crop(2 * width, 0, width, height);
        playerRight1 = noB.crop(0, height, width, height);
        playerRight2 = noB.crop(width, height, width, height);
        playerRight3 = noB.crop(2 * width, height, width, height);
        hardWall = sheet.crop(3 * width, 3 * height, width, height);
        noWall = sheet.crop(0, 4 * height, width, height);
        softWall = sheet.crop(4 * width, 3 * height, width, height);
        softWallDestroyed1 = noB.crop(5 * width, 3 * height, width, height);
        softWallDestroyed2 = noB.crop(6 * width, 3 * height, width, height);
        softWallDestroyed3 = noB.crop(7 * width, 3 * height, width, height);
        softWallDestroyed4 = noB.crop(8 * width, 3 * height, width, height);
        softWallDestroyed5 = noB.crop(9 * width, 3 * height, width, height);
        softWallDestroyed6 = noB.crop(10 * width, 3 * height, width, height);
        bombDefault = noB.crop(width, height * 3, width, height);
        bombSmaller = noB.crop(2 * width, height * 3, width, height);
        bombBigger = noB.crop(0, height * 3, width, height);
        gateSmall = sheet.crop(width * 11, 3 * height, width - 1, height);
        ghost1a = noB.crop(0, 15 * height, width, height);
        ghost1b = noB.crop(width, 15 * height, width, height);
        ghost1c = noB.crop(2 * width, 15 * height, width, height);
        ghost2a = noB.crop(0, 16 * height, width, height);
        ghost2b = noB.crop(width, 16 * height, width, height);
        ghost2c = noB.crop(2 * width, 16 * height, width, height);
        ghost3a = noB.crop(0, 17 * height, width, height);
        ghost3b = noB.crop(width, 17 * height, width, height);
        ghost3c = noB.crop(2 * width, 17 * height, width, height);
        explosionCenter1 = sheet.crop(7 * width, 6 * height, width, height);
        explosionCenter2 = sheet.crop(2 * width, 11 * height, width, height);
        explosionCenter3 = sheet.crop(7 * width, 11 * height, width, height);
        explosionCenter4 = sheet.crop(2 * width,6 * height, width, height);
        explosionHor1 = sheet.crop(8 * width, 6 * height, width, height);
        explosionHor2 = sheet.crop(3 * width, 11 * height, width, height);
        explosionHor3 = sheet.crop(8 * width, 11 * height, width, height);
        explosionHor4 = sheet.crop(3 * width,6 * height, width, height);
        explosionVert1 = sheet.crop(7 * width, 5 * height , width, height);
        explosionVert2 = sheet.crop(2 * width, 10 * height , width, height);
        explosionVert3 = sheet.crop(7 * width, 10 * height , width, height);
        explosionVert4 = sheet.crop(2 * width,5 * height , width, height);
        exploBot1 = sheet.crop(7 * width, 8 * height, width, height);
        exploBot2 = sheet.crop(2 * width, 13 * height, width, height);
        exploBot3 = sheet.crop(7 * width, 13 * height, width, height);
        exploBot4 = sheet.crop(2 * width,8 * height, width, height);
        exploTop1 = sheet.crop(7 * width, 4 * height, width, height);
        exploTop2 = sheet.crop(2 * width, 9 * height, width, height);
        exploTop3 = sheet.crop(7 * width, 9 * height, width, height);
        exploTop4 = sheet.crop(2 * width,4 * height, width, height);
        exploLeft1 = sheet.crop(5 * width, 6 * height, width, height);
        exploLeft2 = sheet.crop(0, 11 * height, width, height);
        exploLeft3 = sheet.crop(5 * width, 11 * height, width, height);
        exploLeft4 = sheet.crop(0, 6 * height, width, height);
        exploRight1 = sheet.crop(9 * width, 6 * height, width, height);
        exploRight2 = sheet.crop(4 * width, 11 * height, width, height);
        exploRight3 = sheet.crop(9 * width, 11 * height, width, height);
        exploRight4 = sheet.crop(4 * width, 6 * height, width, height);
        explosionBoost = sheet.crop( width, 14 * height, width, height);
        runningBoost = sheet.crop( 2 * width, 14 * height, width, height);
        extraBomb = sheet.crop( 0, 14 * height, width, height);
        playerDying1 = noB.crop(0, 2 * height, width, height);
        playerDying2 = noB.crop(width, 2 * height, width, height);
        playerDying3 = noB.crop(2 * width, 2 * height, width, height);
        playerDying4 = noB.crop(3 * width, 2 * height, width, height);
        playerDying5 = noB.crop(4 * width, 2 * height, width, height);
        playerDying6 = noB.crop(5 * width, 2 * height, width, height);
        playerDying7 = noB.crop(6 * width, 2 * height, width, height);
        redGhostDying1 = noB.crop(6 * width, 15 * height, width, height);
        redGhostDying2 = noB.crop(7 * width, 15 * height, width, height);
        redGhostDying3 = noB.crop(8 * width, 15 * height, width, height);
        redGhostDying4 = noB.crop(9 * width, 15 * height, width, height);
        redGhostDying5 = noB.crop(10 * width, 15 * height, width, height);
        purpleGhostDying1 = noB.crop(6 * width, 17 * height, width, height);
        purpleGhostDying2 = noB.crop(7 * width, 17 * height, width, height);
        purpleGhostDying3 = noB.crop(8 * width, 17 * height, width, height);
        purpleGhostDying4 = noB.crop(9 * width, 17 * height, width, height);
        purpleGhostDying5 = noB.crop(10 * width, 17 * height, width, height);
        blueGhostDying1 = noB.crop(6 * width, 16 * height, width, height);
        blueGhostDying2 = noB.crop(7 * width, 18 * height, width, height);
        blueGhostDying3 = noB.crop(8 * width, 18 * height, width, height);
        blueGhostDying4 = noB.crop(9 * width, 18 * height, width, height);
        blueGhostDying5 = noB.crop(10 * width, 18 * height, width, height);

        playerDown[0] = playerDown1;
        playerDown[1] = playerDefault;
        playerDown[2] = playerDown3;
        playerDown[3] = playerDefault;

        playerUp[0] = playerUp1;
        playerUp[1] = playerUp2;
        playerUp[2] = playerUp3;
        playerUp[3] = playerUp2;

        playerLeft[0] = playerLeft1;
        playerLeft[1] = playerLeft2;
        playerLeft[2] = playerLeft3;
        playerLeft[3] = playerLeft2;

        playerRight[0] = playerRight1;
        playerRight[1] = playerRight2;
        playerRight[2] = playerRight3;
        playerRight[3] = playerRight2;

        ghost1move[0] = ghost1a;
        ghost1move[1] = ghost1b;
        ghost1move[2] = ghost1c;
        ghost1move[3] = ghost1b;

        ghost2move[0] = ghost2a;
        ghost2move[1] = ghost2b;
        ghost2move[2] = ghost2c;
        ghost2move[3] = ghost2b;

        ghost3move[0] = ghost3a;
        ghost3move[1] = ghost3b;
        ghost3move[2] = ghost3c;
        ghost3move[3] = ghost3b;

        bombTicking[0] = bombDefault;
        bombTicking[1] = bombBigger;
        bombTicking[2] = bombDefault;
        bombTicking[3] = bombSmaller;

        wallBreaking[0] = softWallDestroyed1;
        wallBreaking[1] = softWallDestroyed2;
        wallBreaking[2] = softWallDestroyed3;
        wallBreaking[3] = softWallDestroyed4;
        wallBreaking[4] = softWallDestroyed5;
        wallBreaking[5] = softWallDestroyed6;

        explosionCenter[0] = explosionCenter1;
        explosionCenter[1] = explosionCenter2;
        explosionCenter[2] = explosionCenter3;
        explosionCenter[3] = explosionCenter2;
        explosionCenter[4] = explosionCenter1;
        explosionCenter[5] = explosionCenter4;

        explosionVert[0] = explosionVert1;
        explosionVert[1] = explosionVert2;
        explosionVert[2] = explosionVert3;
        explosionVert[3] = explosionVert2;
        explosionVert[4] = explosionVert1;
        explosionVert[5] = explosionVert4;

        explosionHor[0] = explosionHor1;
        explosionHor[1] = explosionHor2;
        explosionHor[2] = explosionHor3;
        explosionHor[3] = explosionHor2;
        explosionHor[4] = explosionHor1;
        explosionHor[5] = explosionHor4;

        exploTop[0] = exploTop1;
        exploTop[1] = exploTop2;
        exploTop[2] = exploTop3;
        exploTop[3] = exploTop2;
        exploTop[4] = exploTop1;
        exploTop[5] = exploTop4;

        exploBot[0] = exploBot1;
        exploBot[1] = exploBot2;
        exploBot[2] = exploBot3;
        exploBot[3] = exploBot2;
        exploBot[4] = exploBot1;
        exploBot[5] = exploBot4;

        exploLeft[0] = exploLeft1;
        exploLeft[1] = exploLeft2;
        exploLeft[2] = exploLeft3;
        exploLeft[3] = exploLeft2;
        exploLeft[4] = exploLeft1;
        exploLeft[5] = exploLeft4;

        exploRight[0] = exploRight1;
        exploRight[1] = exploRight2;
        exploRight[2] = exploRight3;
        exploRight[3] = exploRight2;
        exploRight[4] = exploRight1;
        exploRight[5] = exploRight4;

        playerDying[0] = playerDying1;
        playerDying[1] = playerDying2;
        playerDying[2] = playerDying3;
        playerDying[3] = playerDying4;
        playerDying[4] = playerDying5;
        playerDying[5] = playerDying6;
        playerDying[6] = playerDying7;

        redGhostDying[0] = redGhostDying1;
        redGhostDying[1] = redGhostDying2;
        redGhostDying[2] = redGhostDying3;
        redGhostDying[3] = redGhostDying4;
        redGhostDying[4] = redGhostDying5;

        blueGhostDying[0] = blueGhostDying1;
        blueGhostDying[1] = blueGhostDying2;
        blueGhostDying[2] = blueGhostDying3;
        blueGhostDying[3] = blueGhostDying4;
        blueGhostDying[4] = blueGhostDying5;

        purpleGhostDying[0] = purpleGhostDying1;
        purpleGhostDying[1] = purpleGhostDying2;
        purpleGhostDying[2] = purpleGhostDying3;
        purpleGhostDying[3] = purpleGhostDying4;
        purpleGhostDying[4] = purpleGhostDying5;

        Image scaledGateSmallImage = gateSmall.getScaledInstance(Tile.TILE_WIDTH, Tile.TILE_HEIGHT, Image.SCALE_DEFAULT);
        gate = new BufferedImage(Tile.TILE_WIDTH, Tile.TILE_HEIGHT, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = gate.createGraphics();
        g2d.drawImage(scaledGateSmallImage, 0, 0, null);
        g2d.dispose();

    }
}
