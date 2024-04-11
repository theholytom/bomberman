package cz.fel.cvut.pjv.model.entities;

public class Explosion extends CoolStuff{
    int range;
    int duration;

    public Explosion(int x, int y, int range) {
        this.x = x;
        this.y = y;
        this.range = range;
    }

    public void breakWall() {
        // TODO - implement Explosion.breakWall
        throw new UnsupportedOperationException();
    }


}
