package cz.fel.cvut.pjv;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Board;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.model.entities.Bomb;
import cz.fel.cvut.pjv.model.tiles.Tile;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Tests for the board.
 */
public class BoardTest {

    private Board board;

    @Mock
    private Controller controller;

    @BeforeEach
    public void prepare(){
        MockitoAnnotations.openMocks(this);
        Game.LOGGER = Logger.getLogger(Game.class.getName());
        Game.LOGGER.setLevel(Level.OFF);
    }

    private String[] loadFileInStringArray(String path) throws IOException {
        Path file = Paths.get(path);
        String str = Files.readString(file);
        return str.split("\\s+");
    }

    @ParameterizedTest
    @CsvSource({"src/main/resources/boards/board1.txt", "src/main/resources/boards/board2.txt"}) //PREMADE LEVELS
    public void constructorValid(String path) {
        board = new Board(controller, path);

        String[]tokens = new String[0];
        try {
            tokens = loadFileInStringArray(path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        //ASSERTIONS
        int cnt = 0;
        //width and height
        Assertions.assertEquals(Integer.parseInt(tokens[cnt++]), board.getWidth());
        Assertions.assertEquals(Integer.parseInt(tokens[cnt++]), board.getHeight());

        //player coordinates and health
        Assertions.assertEquals(Float.parseFloat(tokens[cnt++]), board.getEntityManager().getPlayer().getX()/ Tile.TILE_WIDTH);
        Assertions.assertEquals(Float.parseFloat(tokens[cnt++]), board.getEntityManager().getPlayer().getY() / Tile.TILE_HEIGHT);
        Assertions.assertEquals(Integer.parseInt(tokens[cnt++]), board.getEntityManager().getPlayer().getHealth());

        //ghosts
        Assertions.assertEquals(Integer.parseInt(tokens[cnt++]), board.getEntityManager().getAllGhosts().size());

        //player bomb count and strength
        Assertions.assertEquals(Integer.parseInt(tokens[cnt++]), board.getEntityManager().getPlayer().getBombsAvailable());
        Assertions.assertEquals(Integer.parseInt(tokens[cnt++]), board.getEntityManager().getPlayer().getBombStrength());

        //gate placed in gameboard behind breakable wall
        Assertions.assertTrue(Tile.gate.getGateX() >= 0);
        Assertions.assertTrue(Tile.gate.getGateX() <= board.getWidth());
        Assertions.assertTrue(Tile.gate.getGateY() >= 0);
        Assertions.assertTrue(Tile.gate.getGateY() <= board.getHeight());
        Assertions.assertEquals(Tile.softWall.getId(), board.getTile(Tile.gate.getGateX(), Tile.gate.getGateY()).getId());

        //same for the boosts
        //Explosion BOOST
        if (Integer.parseInt(tokens[cnt++]) == 1){
            //explosion boost place in board
            Assertions.assertTrue(Tile.explosionBoost.getExplosionBoostX() >= 0);
            Assertions.assertTrue(Tile.explosionBoost.getExplosionBoostX() <= board.getWidth());
            Assertions.assertTrue(Tile.explosionBoost.getExplosionBoostY() >= 0);
            Assertions.assertTrue(Tile.explosionBoost.getExplosionBoostY() <= board.getHeight());
            Assertions.assertEquals(Tile.softWall.getId(), board.getTile(Tile.explosionBoost.getExplosionBoostX(), Tile.explosionBoost.getExplosionBoostY()).getId());
        }

        //Bomb count BOOST
        if (Integer.parseInt(tokens[cnt++]) == 1){
            //bomb count boost place in board
            Assertions.assertTrue(Tile.extraBombBoost.getExtraBombX() >= 0);
            Assertions.assertTrue(Tile.extraBombBoost.getExtraBombX() <= board.getWidth());
            Assertions.assertTrue(Tile.extraBombBoost.getExtraBombY() >= 0);
            Assertions.assertTrue(Tile.extraBombBoost.getExtraBombY() <= board.getHeight());
            Assertions.assertEquals(Tile.softWall.getId(), board.getTile(Tile.extraBombBoost.getExtraBombX(), Tile.extraBombBoost.getExtraBombY()).getId());
        }

        //Run BOOST
        if (Integer.parseInt(tokens[cnt++]) == 1){
            //run boost place in board
            Assertions.assertTrue(Tile.runningBoost.getRunBoostX() >= 0);
            Assertions.assertTrue(Tile.runningBoost.getRunBoostX() <= board.getWidth());
            Assertions.assertTrue(Tile.runningBoost.getRunBoostY() >= 0);
            Assertions.assertTrue(Tile.runningBoost.getRunBoostY() <= board.getWidth());
            Assertions.assertEquals(Tile.softWall.getId(), board.getTile(Tile.runningBoost.getRunBoostX(), Tile.runningBoost.getRunBoostY()).getId());
        }
    }

    @Test
    public void saveThenLoadTestAfterChanges() throws FileNotFoundException {
        constructorValid("src/main/resources/boards/board1.txt");
        // "play the game" - move player, kill one ghost, break walls, place bomb THEN SAVE the game
        //move player
        board.getEntityManager().getPlayer().setX(3 * Tile.TILE_WIDTH);
        board.getEntityManager().getPlayer().setY(8 * Tile.TILE_HEIGHT);
        //kill ghost
        board.getEntityManager().getAllGhosts().remove(0);
        int ghostNum = board.getEntityManager().getAllGhosts().size();
        //break walls
        board.setTile(3,1, 0); //0 - grass tile
        //place bomb
        board.getEntityManager().getBombs().add(new Bomb(controller, 3 * Tile.TILE_WIDTH, 6 * Tile.TILE_HEIGHT));
        //SAVE the world in File
        board.saveGameToFile("saveTest.txt");

        String path = "src/main/resources/boards/saveTest.txt";
        board = new Board(controller, path);

        //Assertions
        constructorValid(path);
        int cnt = 0;
        //Player coordinates
        Assertions.assertEquals(3 * Tile.TILE_WIDTH, board.getEntityManager().getPlayer().getX());
        Assertions.assertEquals(8 * Tile.TILE_HEIGHT, board.getEntityManager().getPlayer().getY());
        //ghost count
        Assertions.assertEquals(ghostNum, board.getEntityManager().getAllGhosts().size());
        //broken wall
        Assertions.assertEquals(0, board.getTile(3,1).getId());
        //bomb in Play
        Assertions.assertEquals(1, board.getEntityManager().getPlayer().getBombStack().size());
    }
}
