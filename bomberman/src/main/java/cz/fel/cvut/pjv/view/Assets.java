package cz.fel.cvut.pjv.view;

import java.awt.image.BufferedImage;

public class Assets {

    private static final int width = 16, height = 16;
    public static BufferedImage playerDefault, hardWall, noWall, softWall, softWallDestroyed1,
            softWallDestroyed2, softWallDestroyed3, softWallDestroyed4, softWallDestroyed5, softWallDestroyed6,
            bombDefault, bombBigger, bombSmaller, gate, playerDown1, playerDown3, playerUp1, playerUp2,
            playerUp3, playerLeft1, playerLeft2, playerLeft3, playerRight1, playerRight2, playerRight3, ghost1a, ghost1b, ghost1c,
            ghost2a, ghost2b, ghost2c, ghost3a, ghost3b, ghost3c;
    public static BufferedImage[] playerDown, playerUp, playerLeft, playerRight, ghost1move, ghost2move, ghost3move, bombTicking;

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
        ghost1a = noB.crop(0, 15 * height, width, height);
        ghost1b = noB.crop(width, 15 * height, width, height);
        ghost1c = noB.crop(2 * width, 15 * height, width, height);
        ghost2a = noB.crop(0, 16 * height, width, height);
        ghost2b = noB.crop(width, 16 * height, width, height);
        ghost2c = noB.crop(2 * width, 16 * height, width, height);
        ghost3a = noB.crop(0, 17 * height, width, height);
        ghost3b = noB.crop(width, 17 * height, width, height);
        ghost3c = noB.crop(2 * width, 17 * height, width, height);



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
    }

}
