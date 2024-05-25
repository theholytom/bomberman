package cz.fel.cvut.pjv.view;

import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.model.tiles.Tile;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;
import java.util.Scanner;

/**
 * Represents a main menu of the game.
 */
public class MainMenu {

    private JFrame frame;
    private CardLayout cardLayout;
    private String title;
    private int width, height;
    private int rows, cols;
    private PrintWriter writer;
    private Random random;
    private int [][] board;

    // PANELS
    private JPanel screen;
    private JPanel mainMenu, menuButtons, menuLogo;
    private JPanel instructions, textArea, backButton;
    private JPanel editor, settings, goBack, play;
    private JPanel loader, home, linkArea, start, checkboxArea, center;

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

    /**
     * Initializes the main menu.
     */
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

    /**
     * Sets the main menu.
     */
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

    /**
     * Sets the instructions panel.
     */
    private void setInfo() {
        instructions = new JPanel(new BorderLayout());
        backButton = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        textArea = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JLabel info = new JLabel("<html>The goal of this game is to kill all enemy ghosts using your bombs and find <br>" +
                "a gate that is hidden behind a wall. The gate is CLOSED until all the ghosts <br>are dead.Throughout the " +
                "game, you can come across power-ups that are also <br>hidden behind walls that can either, increase the speed " +
                "of player, increase the <br>bomb power or add one bomb to place.<br><br>W - move up<br>A - move left<br>S - move down<br>" +
                "D - move right<br>SPACE - place bomb<br>P - pause / resume<br>U - save<br>ESCAPE - quit<br><br></html>");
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

    /**
     * Sets the level editor panel.
     */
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
        playButton.addActionListener(e -> {
            int ghostNum = (int) spinner1.getValue();
            int bombNum = (int) spinner2.getValue();
            int bombPower = (int) spinner3.getValue();
            int hearths = (int) spinner4.getValue();
            boolean runB = checkBox1.isSelected();
            boolean explB = checkbox2.isSelected();
            boolean bombB = checkBox3.isSelected();
            boolean log = logger.isSelected();

            try {
                startGameFromEditor(ghostNum, bombNum, bombPower, hearths, runB, explB, bombB, log);
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        });
        play.add(playButton);

        // add to the main panel
        editor.add(goBack, BorderLayout.PAGE_START);
        editor.add(play, BorderLayout.PAGE_END);
        editor.add(settings, BorderLayout.CENTER);

        // add to the screen
        screen.add(editor, EDITOR);
    }

    /**
     * Sets the loader panel.
     */
    private void setLoader() {
        loader = new JPanel(new BorderLayout());
        center = new JPanel(new BorderLayout());
        home = new JPanel(new FlowLayout(FlowLayout.LEFT, 10,10));
        linkArea = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 60));
        checkboxArea = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        start = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 30));

        //link area button
        JLabel label = new JLabel("Filename: ");
        JTextField text = new JTextField(20);
        linkArea.add(label);
        linkArea.add(text);
        center.add(linkArea, BorderLayout.NORTH);

        // logger checkbox
        JCheckBox logger = new JCheckBox("Logger");
        checkboxArea.add(logger);
        center.add(checkboxArea, BorderLayout.SOUTH);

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
            Path pathWithExtension = Paths.get("src/main/resources/boards/" + path + ".txt");
            if (Objects.equals(path, "")) {
                JOptionPane.showMessageDialog(frame, "Enter filename", "Error", JOptionPane.INFORMATION_MESSAGE);
            } else if (Files.exists(filePath) || Files.exists(pathWithExtension)) {
                if (!path.endsWith(".txt")) {
                    path += ".txt";
                }
                Game game = new Game("Bomberman", 400, 400, path);
                if (logger.isSelected()) {
                    Game.enableLogger = true;
                } else {
                    Game.enableLogger = false;
                }
                game.start();
                Game.LOGGER.info("Game loaded from file: " + path);
            } else {
                JOptionPane.showMessageDialog(frame, "File does not exist", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        start.add(loadButton);

        loader.add(home, BorderLayout.PAGE_START);
        loader.add(start, BorderLayout.PAGE_END);
        loader.add(center, BorderLayout.CENTER);

        screen.add(loader, LOADER);
    }

    /**
     * Starts the game from the editor.
     * @param ghosts number of ghosts
     * @param bombs number of bombs
     * @param bPower bomb power
     * @param lives number of lives
     * @param runB running boost
     * @param explB explosion boost
     * @param bombB extra bomb
     * @param log logger
     * @throws FileNotFoundException if the file is not found
     */
    private void startGameFromEditor(int ghosts, int bombs, int bPower, int lives, boolean runB, boolean explB, boolean bombB, boolean log) throws FileNotFoundException {
        String path = "src/main/resources/boards/editor.txt";
        File file = new File(path);
        PrintWriter w = new PrintWriter(file);
        writer = new PrintWriter(file);
        w.close();
        loadBoard("defaultMap.txt");
        writer.println(cols + " " + rows);
        writer.println("1 1");
        writer.println(lives);
        writer.println(ghosts);
        writer.println(bombs);
        writer.println(bPower);
        writer.println(booleanToInt(explB));
        writer.println(booleanToInt(bombB));
        writer.println(booleanToInt(runB));
        printBoard();
        choosePlaceForGhost(ghosts);

        writer.close();

        Game game = new Game("Bomberman", 400, 400, "editor.txt");
        if (log) {
            Game.enableLogger = true;
        } else {
            Game.enableLogger = false;
        }
        game.start();
        Game.LOGGER.info("Game started from editor");
    }

    /**
     * Converts boolean to integer.
     * @param bool boolean to convert
     * @return 1 if true, 0 if false
     */
    private int booleanToInt(boolean bool) {
        if (bool) {
            return 1;
        }
        return 0;
    }

    /**
     * Loads the board from the file.
     * @param path path to the file
     * @throws FileNotFoundException if the file is not found
     */
    private void loadBoard(String path) throws FileNotFoundException {
        String file = "src/main/resources/maps/" + path;
        File map = new File(file);
        Scanner scanner = new Scanner(map);

        cols = scanner.nextInt();
        rows = scanner.nextInt();

        board = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (scanner.hasNextInt()) { // Ensure there is an integer to read
                    board[i][j] = scanner.nextInt();
                }
            }
        }
        scanner.close();
    }

    /**
     * Prints the board to the file.
     */
    private void printBoard() {
        for (int k = 0; k < rows; k++) {
            for (int l = 0; l < cols; l++) {
                // If this is the last number in the row, print it without a trailing space
                if (l == cols - 1) {
                    writer.print(board[k][l]);
                } else {
                    writer.print(board[k][l] + " ");
                }
            }
            writer.println();
        }
    }

    /**
     * Chooses a place for the ghost.
     * @param numOfGhosts number of ghosts
     */
    private void choosePlaceForGhost(int numOfGhosts) {
        random = new Random();
        ArrayList<Integer[]> coords = new ArrayList<>();
        int[] thisPosition = new int[2];
        for (int i = 0; i < numOfGhosts; i++) {
            int randomNumber = random.nextInt((cols - 1) * (rows - 1));
            boolean ghostPlaced = false;
            int x = 0;
            while (x < cols && !ghostPlaced){
                int y = 0;
                while (y < rows){
                    boolean isNoWall = board[x][y] == 0;
                    boolean protectPlayer = x != 2 && x != 1 && y != 1 && y != 2 && x != 0 && y != 0 && x != 24 && y != 14;
                    thisPosition[0] = x;
                    thisPosition[1] = y;
                    boolean available = availabilityCheck(coords, thisPosition);
                    if (isNoWall && protectPlayer && available){
                        randomNumber--;
                    }
                    if (randomNumber == 0){
                        int randomID = 0;
                        while (randomID == 0) {
                            randomID = random.nextInt(4);
                        }
                        Integer[] position = new Integer[2];
                        position[0] = x;
                        position[1] = y;
                        coords.add(position);
                        writer.println((float) (x * Tile.TILE_WIDTH) + " " + (float) (y * Tile.TILE_HEIGHT) + " " + randomID);
                        ghostPlaced = true;
                        break;
                    }
                    y++;
                }
                x++;
                if (x == rows) x = 0;
            }
        }
    }

    /**
     * Checks the availability of the place for the ghost.
     * @param coords list of coordinates
     * @param newGhost new ghost
     * @return true if the place is available, false otherwise
     */
    private boolean availabilityCheck(ArrayList<Integer[]> coords, int[] newGhost) {
        for (Integer[] ghost : coords) {
            if (ghost[0].equals(newGhost[0]) && ghost[1].equals(newGhost[1])) {
                return false;
            }
        }
        return true;
    }

    /**
     * Shows the panel.
     * @param id id of the panel
     */
    private void showPanel(String id) {
        cardLayout.show(screen, id);
    }
}
