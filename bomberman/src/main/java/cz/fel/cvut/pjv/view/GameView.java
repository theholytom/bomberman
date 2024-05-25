package cz.fel.cvut.pjv.view;

import javax.swing.*;
import java.awt.*;

/**
 * Represents a game view.
 */
public class GameView {

    private JFrame frame;
    private Canvas canvas;
    private String title;
    private int width, height;

    public GameView(String title, int width, int height) {
        this.title = title;
        this.width = width;
        this.height = height;

        createDisplay();
    }

    /**
     * Creates a window for the game.
     */
    private void createDisplay() {
        frame = new JFrame(title);
        frame.setSize(width, height);
        // terminate the program when the window is closed
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        // resist resizing
        frame.setResizable(false);
        // center the window
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        canvas = new Canvas();
        canvas.setPreferredSize(new Dimension(width, height));
        canvas.setMaximumSize(new Dimension(width, height));
        canvas.setMinimumSize(new Dimension(width, height));
        canvas.setFocusable(false);

        frame.add(canvas);
        // resize the window to fit the canvas
        frame.pack();
    }

    // GETTERS AND SETTERS

    public Canvas getCanvas() {
        return canvas;
    }

    public JFrame getFrame() {
        return frame;
    }
}
