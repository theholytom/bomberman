package cz.fel.cvut.pjv.view;

import cz.fel.cvut.pjv.model.tiles.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

/**
 * Loads and stores all assets.
 */
public class Assets {

    private static final int width = 16, height = 16;
    public static Map<String, BufferedImage> images = new HashMap<>();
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

        images.put("playerDefault", noB.crop((4 * width), 0, width, height));
        images.put("playerDown1", noB.crop(3 * width, 0, width, height));
        images.put("playerDown3", noB.crop(5 * width, 0, width, height));
        images.put("playerUp1", noB.crop(3 * width, height, width, height));
        images.put("playerUp2", noB.crop(4 * width, height, width, height));
        images.put("playerUp3", noB.crop(5 * width, height, width, height));
        images.put("playerLeft1", noB.crop(0, 0, width, height));
        images.put("playerLeft2", noB.crop(width, 0, width, height));
        images.put("playerLeft3", noB.crop(2 * width, 0, width, height));
        images.put("playerRight1", noB.crop(0, height, width, height));
        images.put("playerRight2", noB.crop(width, height, width, height));
        images.put("playerRight3", noB.crop(2 * width, height, width, height));
        images.put("hardWall", sheet.crop(3 * width, 3 * height, width, height));
        images.put("noWall", sheet.crop(0, 4 * height, width, height));
        images.put("softWall", sheet.crop(4 * width, 3 * height, width, height));
        images.put("softWallDestroyed1", noB.crop(5 * width, 3 * height, width, height));
        images.put("softWallDestroyed2", noB.crop(6 * width, 3 * height, width, height));
        images.put("softWallDestroyed3", noB.crop(7 * width, 3 * height, width, height));
        images.put("softWallDestroyed4", noB.crop(8 * width, 3 * height, width, height));
        images.put("softWallDestroyed5", noB.crop(9 * width, 3 * height, width, height));
        images.put("softWallDestroyed6", noB.crop(10 * width, 3 * height, width, height));
        images.put("bombDefault", noB.crop(width, height * 3, width, height));
        images.put("bombSmaller", noB.crop(2 * width, height * 3, width, height));
        images.put("bombBigger", noB.crop(0, height * 3, width, height));
        images.put("gateSmall", sheet.crop(width * 11, 3 * height, width - 1, height));
        images.put("ghost1a", noB.crop(0, 15 * height, width, height));
        images.put("ghost1b", noB.crop(width, 15 * height, width, height));
        images.put("ghost1c", noB.crop(2 * width, 15 * height, width, height));
        images.put("ghost2a", noB.crop(0, 16 * height, width, height));
        images.put("ghost2b", noB.crop(width, 16 * height, width, height));
        images.put("ghost2c", noB.crop(2 * width, 16 * height, width, height));
        images.put("ghost3a", noB.crop(0, 17 * height, width, height));
        images.put("ghost3b", noB.crop(width, 17 * height, width, height));
        images.put("ghost3c", noB.crop(2 * width, 17 * height, width, height));
        images.put("explosionCenter1", sheet.crop(7 * width, 6 * height, width, height));
        images.put("explosionCenter2", sheet.crop(2 * width, 11 * height, width, height));
        images.put("explosionCenter3", sheet.crop(7 * width, 11 * height, width, height));
        images.put("explosionCenter4", sheet.crop(2 * width, 6 * height, width, height));
        images.put("explosionHor1", sheet.crop(8 * width, 6 * height, width, height));
        images.put("explosionHor2", sheet.crop(3 * width, 11 * height, width, height));
        images.put("explosionHor3", sheet.crop(8 * width, 11 * height, width, height));
        images.put("explosionHor4", sheet.crop(3 * width, 6 * height, width, height));
        images.put("explosionVert1", sheet.crop(7 * width, 5 * height, width, height));
        images.put("explosionVert2", sheet.crop(2 * width, 10 * height, width, height));
        images.put("explosionVert3", sheet.crop(7 * width, 10 * height, width, height));
        images.put("explosionVert4", sheet.crop(2 * width, 5 * height, width, height));
        images.put("exploBot1", sheet.crop(7 * width, 8 * height, width, height));
        images.put("exploBot2", sheet.crop(2 * width, 13 * height, width, height));
        images.put("exploBot3", sheet.crop(7 * width, 13 * height, width, height));
        images.put("exploBot4", sheet.crop(2 * width, 8 * height, width, height));
        images.put("exploTop1", sheet.crop(7 * width, 4 * height, width, height));
        images.put("exploTop2", sheet.crop(2 * width, 9 * height, width, height));
        images.put("exploTop3", sheet.crop(7 * width, 9 * height, width, height));
        images.put("exploTop4", sheet.crop(2 * width, 4 * height, width, height));
        images.put("exploLeft1", sheet.crop(5 * width, 6 * height, width, height));
        images.put("exploLeft2", sheet.crop(0, 11 * height, width, height));
        images.put("exploLeft3", sheet.crop(5 * width, 11 * height, width, height));
        images.put("exploLeft4", sheet.crop(0, 6 * height, width, height));
        images.put("exploRight1", sheet.crop(9 * width, 6 * height, width, height));
        images.put("exploRight2", sheet.crop(4 * width, 11 * height, width, height));
        images.put("exploRight3", sheet.crop(9 * width, 11 * height, width, height));
        images.put("exploRight4", sheet.crop(4 * width, 6 * height, width, height));
        images.put("explosionBoost", sheet.crop(width, 14 * height, width, height));
        images.put("runningBoost", sheet.crop(2 * width, 14 * height, width, height));
        images.put("bombBoost", sheet.crop(0, 14 * height, width, height));
        images.put("redGhostDying1", noB.crop(6 * width, 15 * height, width, height));
        images.put("redGhostDying2", noB.crop(7 * width, 15 * height, width, height));
        images.put("redGhostDying3", noB.crop(8 * width, 15 * height, width, height));
        images.put("redGhostDying4", noB.crop(9 * width, 15 * height, width, height));
        images.put("redGhostDying5", noB.crop(10 * width, 15 * height, width, height));
        images.put("blueGhostDying1", noB.crop(6 * width, 16 * height, width, height));
        images.put("blueGhostDying2", noB.crop(7 * width, 18 * height, width, height));
        images.put("blueGhostDying3", noB.crop(8 * width, 18 * height, width, height));
        images.put("blueGhostDying4", noB.crop(9 * width, 18 * height, width, height));
        images.put("blueGhostDying5", noB.crop(10 * width, 18 * height, width, height));
        images.put("purpleGhostDying1", noB.crop(6 * width, 17 * height, width, height));
        images.put("purpleGhostDying2", noB.crop(7 * width, 17 * height, width, height));
        images.put("purpleGhostDying3", noB.crop(8 * width, 17 * height, width, height));
        images.put("purpleGhostDying4", noB.crop(9 * width, 17 * height, width, height));
        images.put("purpleGhostDying5", noB.crop(10 * width, 17 * height, width, height));
        images.put("playerDying1", noB.crop(0, 2 * height, width, height));
        images.put("playerDying2", noB.crop(width, 2 * height, width, height));
        images.put("playerDying3", noB.crop(2 * width, 2 * height, width, height));
        images.put("playerDying4", noB.crop(3 * width, 2 * height, width, height));
        images.put("playerDying5", noB.crop(4 * width, 2 * height, width, height));
        images.put("playerDying6", noB.crop(5 * width, 2 * height, width, height));
        images.put("playerDying7", noB.crop(6 * width, 2 * height, width, height));

        // Player animations
        playerDown[0] = images.get("playerDown1");
        playerDown[1] = images.get("playerDefault");
        playerDown[2] = images.get("playerDown3");
        playerDown[3] = images.get("playerDefault");

        playerUp[0] = images.get("playerUp1");
        playerUp[1] = images.get("playerUp2");
        playerUp[2] = images.get("playerUp3");
        playerUp[3] = images.get("playerUp2");

        playerLeft[0] = images.get("playerLeft1");
        playerLeft[1] = images.get("playerLeft2");
        playerLeft[2] = images.get("playerLeft3");
        playerLeft[3] = images.get("playerLeft2");

        playerRight[0] = images.get("playerRight1");
        playerRight[1] = images.get("playerRight2");
        playerRight[2] = images.get("playerRight3");
        playerRight[3] = images.get("playerRight2");

        // Ghost 1 animations
        ghost1move[0] = images.get("ghost1a");
        ghost1move[1] = images.get("ghost1b");
        ghost1move[2] = images.get("ghost1c");
        ghost1move[3] = images.get("ghost1b");

        // Ghost 2 animations
        ghost2move[0] = images.get("ghost2a");
        ghost2move[1] = images.get("ghost2b");
        ghost2move[2] = images.get("ghost2c");
        ghost2move[3] = images.get("ghost2b");

        // Ghost 3 animations
        ghost3move[0] = images.get("ghost3a");
        ghost3move[1] = images.get("ghost3b");
        ghost3move[2] = images.get("ghost3c");
        ghost3move[3] = images.get("ghost3b");

        // Bomb animations
        bombTicking[0] = images.get("bombDefault");
        bombTicking[1] = images.get("bombBigger");
        bombTicking[2] = images.get("bombDefault");
        bombTicking[3] = images.get("bombSmaller");

        // Wall breaking animations
        wallBreaking[0] = images.get("softWallDestroyed1");
        wallBreaking[1] = images.get("softWallDestroyed2");
        wallBreaking[2] = images.get("softWallDestroyed3");
        wallBreaking[3] = images.get("softWallDestroyed4");
        wallBreaking[4] = images.get("softWallDestroyed5");
        wallBreaking[5] = images.get("softWallDestroyed6");

        // Explosion animations
        explosionCenter[0] = images.get("explosionCenter1");
        explosionCenter[1] = images.get("explosionCenter2");
        explosionCenter[2] = images.get("explosionCenter3");
        explosionCenter[3] = images.get("explosionCenter2");
        explosionCenter[4] = images.get("explosionCenter1");
        explosionCenter[5] = images.get("explosionCenter4");

        explosionHor[0] = images.get("explosionHor1");
        explosionHor[1] = images.get("explosionHor2");
        explosionHor[2] = images.get("explosionHor3");
        explosionHor[3] = images.get("explosionHor2");
        explosionHor[4] = images.get("explosionHor1");
        explosionHor[5] = images.get("explosionHor4");

        explosionVert[0] = images.get("explosionVert1");
        explosionVert[1] = images.get("explosionVert2");
        explosionVert[2] = images.get("explosionVert3");
        explosionVert[3] = images.get("explosionVert2");
        explosionVert[4] = images.get("explosionVert1");
        explosionVert[5] = images.get("explosionVert4");

        exploBot[0] = images.get("exploBot1");
        exploBot[1] = images.get("exploBot2");
        exploBot[2] = images.get("exploBot3");
        exploBot[3] = images.get("exploBot2");
        exploBot[4] = images.get("exploBot1");
        exploBot[5] = images.get("exploBot4");

        exploTop[0] = images.get("exploTop1");
        exploTop[1] = images.get("exploTop2");
        exploTop[2] = images.get("exploTop3");
        exploTop[3] = images.get("exploTop2");
        exploTop[4] = images.get("exploTop1");
        exploTop[5] = images.get("exploTop4");

        exploLeft[0] = images.get("exploLeft1");
        exploLeft[1] = images.get("exploLeft2");
        exploLeft[2] = images.get("exploLeft3");
        exploLeft[3] = images.get("exploLeft2");
        exploLeft[4] = images.get("exploLeft1");
        exploLeft[5] = images.get("exploLeft4");

        exploRight[0] = images.get("exploRight1");
        exploRight[1] = images.get("exploRight2");
        exploRight[2] = images.get("exploRight3");
        exploRight[3] = images.get("exploRight2");
        exploRight[4] = images.get("exploRight1");
        exploRight[5] = images.get("exploRight4");

        // Player dying animation
        playerDying[0] = images.get("playerDying1");
        playerDying[1] = images.get("playerDying2");
        playerDying[2] = images.get("playerDying3");
        playerDying[3] = images.get("playerDying4");
        playerDying[4] = images.get("playerDying5");
        playerDying[5] = images.get("playerDying6");
        playerDying[6] = images.get("playerDying7");

        // Ghost dying animations
        redGhostDying[0] = images.get("redGhostDying1");
        redGhostDying[1] = images.get("redGhostDying2");
        redGhostDying[2] = images.get("redGhostDying3");
        redGhostDying[3] = images.get("redGhostDying4");
        redGhostDying[4] = images.get("redGhostDying5");

        blueGhostDying[0] = images.get("blueGhostDying1");
        blueGhostDying[1] = images.get("blueGhostDying2");
        blueGhostDying[2] = images.get("blueGhostDying3");
        blueGhostDying[3] = images.get("blueGhostDying4");
        blueGhostDying[4] = images.get("blueGhostDying5");

        purpleGhostDying[0] = images.get("purpleGhostDying1");
        purpleGhostDying[1] = images.get("purpleGhostDying2");
        purpleGhostDying[2] = images.get("purpleGhostDying3");
        purpleGhostDying[3] = images.get("purpleGhostDying4");
        purpleGhostDying[4] = images.get("purpleGhostDying5");

        Image scaledGateSmallImage = images.get("gateSmall").getScaledInstance(Tile.TILE_WIDTH, Tile.TILE_HEIGHT, Image.SCALE_DEFAULT);
        BufferedImage gate = new BufferedImage(Tile.TILE_WIDTH, Tile.TILE_HEIGHT, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = gate.createGraphics();
        g2d.drawImage(scaledGateSmallImage, 0, 0, null);
        g2d.dispose();
        images.put("gate", gate);
    }

    /**
     * Retrieves a specific tile image.
     *
     * @param id The tileID to retrieve.
     * @return The corresponding image.
     */
    public static BufferedImage getImage(int id) {
        return switch (id) {
            case 1 -> images.get("hardWall");
            case 0 -> images.get("noWall");
            case 2 -> images.get("softWall");
            case 6 -> images.get("gate");
            case 3 -> images.get("explosionBoost");
            case 4 -> images.get("runningBoost");
            case 5 -> images.get("bombBoost");
            default -> null;
        };
    }
}
