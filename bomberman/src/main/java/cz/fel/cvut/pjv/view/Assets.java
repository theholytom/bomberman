package cz.fel.cvut.pjv.view;

import java.awt.image.BufferedImage;

public class Assets {

    private static final int width = 16, height = 16;
    public static BufferedImage playerDefault, hardWall, noWall, softWall, softWallDestroyed1,
            softWallDestroyed2, softWallDestroyed3, softWallDestroyed4, softWallDestroyed5, softWallDestroyed6,
            bombDefault, bombBigger, bombSmaller, gate, playerDown1, playerDown3, playerUp1, playerUp2,
            playerUp3, playerLeft1, playerLeft2, playerLeft3, playerRight1, playerRight2, playerRight3;

    public static void init() {
        SpriteSheet sheet = new SpriteSheet(ImageLoader.loadImage("/textures/sprites.png"));

        playerDefault = sheet.crop((4 * width), 0, width, height);
        playerDown1 = sheet.crop(3 * width, 0, width, height);
        playerDown3 = sheet.crop(5 * width, 0, width, height);
        playerUp1 = sheet.crop(3 * width, height, width, height);
        playerUp2 = sheet.crop(4 * width, height, width, height);
        playerUp3 = sheet.crop(5 * width, height, width, height);
        playerLeft1 = sheet.crop(0, 0, width, height);
        playerLeft2 = sheet.crop(width, 0, width, height);
        playerLeft3 = sheet.crop(2 * width, 0, width, height);
        playerRight1 = sheet.crop(0, height, width, height);
        playerRight2 = sheet.crop(width, height, width, height);
        playerRight3 = sheet.crop(2 * width, height, width, height);
        hardWall = sheet.crop(3 * width, 3 * height, width, height);
        noWall = sheet.crop(0, 4 * height, width, height);
        softWall = sheet.crop(4 * width, 3 * height, width, height);
        softWallDestroyed1 = sheet.crop(5 * width, 3 * height, width, height);
        softWallDestroyed2 = sheet.crop(6 * width, 3 * height, width, height);
        softWallDestroyed3 = sheet.crop(7 * width, 3 * height, width, height);
        softWallDestroyed4 = sheet.crop(8 * width, 3 * height, width, height);
        softWallDestroyed5 = sheet.crop(9 * width, 3 * height, width, height);
        softWallDestroyed6 = sheet.crop(10 * width, 3 * height, width, height);
        bombDefault = sheet.crop(width, height * 3, width, height);
        bombSmaller = sheet.crop(2 * width, height * 3, width, height);
        bombBigger = sheet.crop(3 * width, height * 3, width, height);
        gate = sheet.crop(width * 11, 3 * height, width, height);
        //add explosion, enemy, powerups

    }
}
