package cz.fel.cvut.pjv.view;

import cz.fel.cvut.pjv.model.Game;

import javax.swing.*;
import java.awt.*;

public class MainMenu {

    private JFrame frame;
    private CardLayout cardLayout;
    private String title;
    private int width, height;

    // PANELS
    private JPanel screen;
    private JPanel mainMenu, menuButtons, menuLogo;
    private JPanel instructions, textArea, backButton;
    private JPanel editor, settings, goBack, play;
    private JPanel loader, home, linkArea, start;

    final static String MAINMENU = "Menu";
    final static String INSTRUCTIONS = "Info";
    final static String EDITOR = "editor";

    // components
    private JButton startGameButton, instructionsButton, settingsButton, loadMapButton, exitButton, returnFromInfo,
                    returnFromEditor, playButton;

    public MainMenu(String title, int width, int height) {
        this.title = title;
        this.width = width;
        this.height = height;

        init();
    }

    private void init() {
        frame = new JFrame(title);
        frame.setSize(width, height);
        // terminate the program when the window is closed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // resist resizing
        frame.setResizable(false);
        // center the window
        frame.setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        screen = new JPanel(cardLayout);
        frame.add(screen);

        //methods
        setMenu();
        setInfo();
        setLevelEditor();
        setLoader();

        showPanel(MAINMENU);

        frame.setVisible(true);
    }

    private void setMenu() {
        mainMenu = new JPanel(new BorderLayout());
        menuLogo = new JPanel();
        menuButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 30));

        // logo
        ImageIcon icon = new ImageIcon("src/main/resources/textures/menulogo.png");
        ImageIcon scaled = new ImageIcon(icon.getImage().getScaledInstance(440, 224, Image.SCALE_DEFAULT));
        JLabel label = new JLabel(scaled);
        menuLogo.add(label);
        menuLogo.setBackground(Color.BLACK);

        startGameButton = new JButton("Start Game");
        startGameButton.setMargin(new Insets(10,10,10,10));
        startGameButton.addActionListener(e -> {
            Game game = new Game("Bomberman", 400, 400);
            game.start();
        });
        instructionsButton = new JButton("Info");
        instructionsButton.addActionListener(e -> {
            showPanel(INSTRUCTIONS);
        });
        settingsButton = new JButton("Level Editor");
        settingsButton.addActionListener(e -> {
            showPanel(EDITOR);
        });
        loadMapButton = new JButton("Load Game");
        exitButton = new JButton("Exit");
        exitButton.addActionListener(e -> {
            System.exit(0);
        });
        menuButtons.setBackground(Color.BLACK);


        menuButtons.add(instructionsButton);
        menuButtons.add(settingsButton);
        menuButtons.add(startGameButton);
        menuButtons.add(loadMapButton);
        menuButtons.add(exitButton);

        mainMenu.add(menuLogo);
        mainMenu.add(menuButtons, BorderLayout.PAGE_END);
        screen.add(mainMenu, MAINMENU);
    }

    private void setInfo() {
        instructions = new JPanel(new BorderLayout());
        backButton = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        textArea = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JLabel info = new JLabel("<html>The goal of this game is to kill all enemy ghosts using our bombs and find <br>" +
                "a gate that is hidden behind a wall. Throughout the game, you can <br>come across power-ups that are also " +
                "hidden behind walls that can either,<br> increase the speed of player, increase the bomb power or add one" +
                " bomb to place.<br><br>W - move up<br>A - move left<br>S - move down<br>D - move right<br>SPACE - place bomb<br><br></html>");
        textArea.add(info);

        returnFromInfo = new JButton("Back to Menu");
        returnFromInfo.addActionListener(e -> {
            showPanel(MAINMENU);
        });
        backButton.add(returnFromInfo);



        instructions.add(backButton, BorderLayout.PAGE_START);
        instructions.add(textArea);

        screen.add(instructions, INSTRUCTIONS);
    }

    private void setLevelEditor() {
        editor = new JPanel(new BorderLayout());
        goBack = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        settings = new JPanel(new BorderLayout());
        play = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));

        returnFromEditor = new JButton("Back to Menu");
        returnFromEditor.addActionListener(e -> {
            showPanel(MAINMENU);
        });
        goBack.add(returnFromEditor);

        playButton = new JButton("Play");
        playButton.setMargin(new Insets(5,5,5,5));
        play.add(playButton);

        editor.add(goBack, BorderLayout.PAGE_START);
        editor.add(play, BorderLayout.PAGE_END);

        screen.add(editor, EDITOR);
    }

    private void setLoader() {

    }

    private void showPanel(String id) {
        cardLayout.show(screen, id);
    }
}
