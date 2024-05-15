package cz.fel.cvut.pjv.view;

import cz.fel.cvut.pjv.model.Game;

import javax.swing.*;
import java.awt.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;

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

    final static String MAINMENU = "menu";
    final static String INSTRUCTIONS = "info";
    final static String EDITOR = "editor";
    final static String LOADER = "loader";

    // components
    private JButton startGameButton, instructionsButton, settingsButton, loadMapButton, exitButton, returnFromInfo,
                    returnFromEditor, playButton, returnFromLoader, loadButton;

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
            Game game = new Game("Bomberman", 400, 400, "board1.txt");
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
        loadMapButton.addActionListener(e -> {
            showPanel(LOADER);
        });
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

        JLabel info = new JLabel("<html>The goal of this game is to kill all enemy ghosts using your bombs and find <br>" +
                "a gate that is hidden behind a wall. The gate is CLOSED until all the ghosts <br>are dead.Throughout the " +
                "game, you can come across power-ups that are also <br>hidden behind walls that can either, increase the speed " +
                "of player, increase the <br>bomb power or add one bomb to place.<br><br>W - move up<br>A - move left<br>S - move down<br>" +
                "D - move right<br>SPACE - place bomb<br>P - pause / resume<br>ESCAPE - quit<br><br></html>");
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
        settings = new JPanel();
        settings.setLayout(new BoxLayout(settings, BoxLayout.Y_AXIS)); // Set layout to BoxLayout
        play = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));

        // settings
        //number of ghosts
        JPanel ghosts = new JPanel(new FlowLayout());
        JLabel label1 = new JLabel("Number of ghosts: ");
        SpinnerModel numOfGhosts = new SpinnerNumberModel(1, 0, 10, 1);
        JSpinner spinner1 = new JSpinner(numOfGhosts);
        JComponent comp1 = spinner1.getEditor();
        JFormattedTextField field1 = (JFormattedTextField) comp1.getComponent(0);
        field1.setEditable(false);
        ghosts.add(label1);
        ghosts.add(spinner1);
        settings.add(ghosts);
        // number of bombs
        JPanel bombs = new JPanel(new FlowLayout());
        JLabel label2 = new JLabel("Number of bombs available: ");
        SpinnerModel numOfBombs = new SpinnerNumberModel(1, 1, 10, 1);
        JSpinner spinner2 = new JSpinner(numOfBombs);
        JComponent comp2 = spinner2.getEditor();
        JFormattedTextField field2 = (JFormattedTextField) comp2.getComponent(0);
        field2.setEditable(false);
        bombs.add(label2);
        bombs.add(spinner2);
        settings.add(bombs);
        // bomb strength
        JPanel strength = new JPanel(new FlowLayout());
        JLabel label3 = new JLabel("Bomb strength: ");
        SpinnerModel bombStrength = new SpinnerNumberModel(1, 1, 20, 1);
        JSpinner spinner3 = new JSpinner(bombStrength);
        JComponent comp3 = spinner3.getEditor();
        JFormattedTextField field3 = (JFormattedTextField) comp3.getComponent(0);
        field3.setEditable(false);
        strength.add(label3);
        strength.add(spinner3);
        settings.add(strength);
        // player health
        JPanel health = new JPanel(new FlowLayout());
        JLabel label4 = new JLabel("Number of player lives: ");
        SpinnerModel lives = new SpinnerNumberModel(1, 1, 10, 1);
        JSpinner spinner4 = new JSpinner(lives);
        JComponent comp4 = spinner4.getEditor();
        JFormattedTextField field4 = (JFormattedTextField) comp4.getComponent(0);
        field4.setEditable(false);
        health.add(label4);
        health.add(spinner4);
        settings.add(health);
        // running boost
        JPanel extras = new JPanel(new FlowLayout());
        JCheckBox checkBox1 = new JCheckBox("Running Boost");
        extras.add(checkBox1);
        // explosion boost
        JCheckBox checkbox2 = new JCheckBox("Explosion Boost");
        extras.add(checkbox2);
        // bomb boost
        JCheckBox checkBox3 = new JCheckBox("Extra Bomb");
        extras.add(checkBox3);
        // logger
        JCheckBox logger = new JCheckBox("Logger");
        extras.add(logger);
        settings.add(extras);


        // go back button
        returnFromEditor = new JButton("Back to Menu");
        returnFromEditor.addActionListener(e -> {
            showPanel(MAINMENU);
        });
        goBack.add(returnFromEditor);

        // play button
        playButton = new JButton("Play");
        playButton.setMargin(new Insets(5,5,5,5));
        play.add(playButton);

        // add to the main panel
        editor.add(goBack, BorderLayout.PAGE_START);
        editor.add(play, BorderLayout.PAGE_END);
        editor.add(settings, BorderLayout.CENTER);

        // add to the screen
        screen.add(editor, EDITOR);
    }

    private void setLoader() {
        loader = new JPanel(new BorderLayout());
        home = new JPanel(new FlowLayout(FlowLayout.LEFT, 10,10));
        linkArea = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 40));
        start = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 30));

        //link area button
        JLabel label = new JLabel("Filename: ");
        JTextField text = new JTextField(20);
        linkArea.add(label);
        linkArea.add(text);

        // back to menu button
        returnFromLoader = new JButton("Back to Menu");
        returnFromLoader.addActionListener(e -> {
            showPanel(MAINMENU);
        });
        home.add(returnFromLoader);

        // load button
        loadButton = new JButton("Load Map");
        loadButton.setMargin(new Insets(5,5,5,5));
        loadButton.addActionListener(e -> {
            String path = text.getText();
            Path filePath = Paths.get("src/main/resources/boards/" + path);
            if (Objects.equals(path, "")) {
                JOptionPane.showMessageDialog(frame, "Enter filename", "Error", JOptionPane.INFORMATION_MESSAGE);
            } else if (Files.exists(filePath)) {
                Game game = new Game("Bomberman", 400, 400, path);
                game.start();
            } else {
                JOptionPane.showMessageDialog(frame, "File does not exist", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        start.add(loadButton);

        loader.add(home, BorderLayout.PAGE_START);
        loader.add(start, BorderLayout.PAGE_END);
        loader.add(linkArea, BorderLayout.CENTER);

        screen.add(loader, LOADER);
    }

    private void showPanel(String id) {
        cardLayout.show(screen, id);
    }
}
