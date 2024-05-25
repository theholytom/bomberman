package cz.fel.cvut.pjv.view;

import java.awt.image.BufferedImage;


/**
 * Represents an animation.
 */
public class Animation {

    private int speed, index;
    private BufferedImage[] frames;
    private long lastTime, timer;

    public Animation(int speed, BufferedImage[] frames) {
        this.speed = speed;
        this.frames = frames;
        index = 0;
        timer = 0;
        lastTime = System.currentTimeMillis();
    }

    /**
     * Updates the animation.
     */
    public void tick() {
        timer += System.currentTimeMillis() - lastTime;
        lastTime = System.currentTimeMillis();

        if (timer > speed) {
            index++;
            timer = 0;
            if (index >= frames.length) {
                index = 0;
            }
        }
    }

    /**
     * @return current frame of the animation
     */
    public BufferedImage getCurrentFrame() {
        return frames[index];
    }
}
