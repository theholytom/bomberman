package cz.fel.cvut.pjv.model.states;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Game;

import java.awt.*;

public abstract class State {

    private static State currentState = null;

    public static void setState(State state) {
        currentState = state;
    }

    public static State getState() {
        return currentState;
    }

    // CLASS

    protected Controller controller;

    public State(Controller controller) {
        this.controller = controller;
    }

    public abstract void tick();

    public abstract void render(Graphics g);
}
