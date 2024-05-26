package cz.fel.cvut.pjv;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.model.Board;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.model.entities.Player;
import cz.fel.cvut.pjv.model.tiles.Tile;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.logging.Level;
import java.util.logging.Logger;

import static org.mockito.Mockito.when;

/**
 * Tests for the player.
 */
public class PlayerTest {

    private Board board;

    @Mock
    private Controller controller;

    @BeforeEach
    public void prepare() {
        MockitoAnnotations.openMocks(this);
        Game.LOGGER = Logger.getLogger(Game.class.getName());
        Game.LOGGER.setLevel(Level.OFF);
        board = new Board(controller, "src/main/resources/boards/board1.txt");
        when(controller.getBoard()).thenReturn(board);
    }

    @Test
    public void constructorTest(){
        Player player = new Player(controller, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);

        //Assertions
        Assertions.assertEquals(Tile.TILE_WIDTH, player.getX());
        Assertions.assertEquals(Tile.TILE_HEIGHT, player.getY());
    }

    @Test
    public void moveRightToGrassTest(){
        float oldX = board.getEntityManager().getPlayer().getX();
        float oldY = board.getEntityManager().getPlayer().getY();

        //MOVING RIGHT ON GRASS TILE
        Assertions.assertEquals(0, board.getTile((int)(oldX / Tile.TILE_WIDTH) + 1, (int)oldY / Tile.TILE_HEIGHT).getId());
        board.getEntityManager().getPlayer().setxMove( + Tile.TILE_WIDTH);
        board.getEntityManager().getPlayer().move();

        //move success
        Assertions.assertEquals(oldX + Tile.TILE_WIDTH, board.getEntityManager().getPlayer().getX());
    }

    @Test
    public void moveRightToWallTest(){
        float oldX = board.getEntityManager().getPlayer().getX();
        float oldY = board.getEntityManager().getPlayer().getY();

        //MOVING RIGHT TO THE WALL
        board.setTile((int)(oldX / Tile.TILE_WIDTH) + 1,(int)oldY / Tile.TILE_HEIGHT, 2);
        board.getEntityManager().getPlayer().setxMove(+Tile.TILE_WIDTH);
        board.getEntityManager().getPlayer().move();

        //move NOT success - player get stuck right next to the wall
        int tileOnTheRightX = (int)(oldX / Tile.TILE_WIDTH) + 1;
        Player player = board.getEntityManager().getPlayer();
        Float expectedX = (float)tileOnTheRightX * Tile.TILE_WIDTH - player.getBounds().x - player.getBounds().width - 1;
        Assertions.assertEquals(expectedX, board.getEntityManager().getPlayer().getX());
    }

    @Test
    public void moveLeftToWallTest(){
        float oldX = board.getEntityManager().getPlayer().getX();

        //MOVING LEFT TO THE WALL
        //try to move to the center of left tile - wall
        board.getEntityManager().getPlayer().setxMove(-Tile.TILE_WIDTH);
        board.getEntityManager().getPlayer().move();

        //move NOT success - player get stuck right next to the wall
        int tileOnTheLeftX = (int)(oldX / Tile.TILE_WIDTH) - 1;
        Player player = board.getEntityManager().getPlayer();
        //expectedX is value of x coordinates right next to the wall
        Float expectedX = (float)tileOnTheLeftX * Tile.TILE_WIDTH + Tile.TILE_WIDTH - player.getBounds().x;
        Assertions.assertEquals(expectedX, board.getEntityManager().getPlayer().getX());

    }

    @Test
    public void moveLeftToGrassTest(){
        float oldX = board.getEntityManager().getPlayer().getX();
        float oldY = board.getEntityManager().getPlayer().getY();
        //reset player
        board.getEntityManager().getPlayer().setX(oldX + Tile.TILE_WIDTH);

        //MOVING LEFT ON GRASS TILE
        //check if tile on left is grass
        Assertions.assertEquals(0, board.getTile((int)(oldX / Tile.TILE_WIDTH), (int)(oldY / Tile.TILE_HEIGHT)).getId());
        //move to the center of left tile
        board.getEntityManager().getPlayer().setxMove(-Tile.TILE_WIDTH);
        board.getEntityManager().getPlayer().move();
        //move success
        Assertions.assertEquals(oldX, board.getEntityManager().getPlayer().getX());
    }

    @Test
    public void moveUpToGrassTest(){
        float oldX = board.getEntityManager().getPlayer().getX();
        float oldY = board.getEntityManager().getPlayer().getY();
        //reset player
        board.getEntityManager().getPlayer().setY(oldY + Tile.TILE_HEIGHT);

        //MOVING LEFT ON GRASS TILE
        //check if tile above is grass
        Assertions.assertEquals(0, board.getTile((int)(oldX / Tile.TILE_WIDTH), (int)(oldY / Tile.TILE_HEIGHT)).getId());
        //move to the center of tile above
        board.getEntityManager().getPlayer().setyMove(-Tile.TILE_HEIGHT);
        board.getEntityManager().getPlayer().move();

        //move success
        Assertions.assertEquals(oldY, board.getEntityManager().getPlayer().getY());
    }

    @Test
    public void moveUpToWallTest(){
        float oldY = board.getEntityManager().getPlayer().getY();

        //MOVING UP TO THE WALL
        //try to move up to the center of tile - wall
        board.getEntityManager().getPlayer().setyMove(-Tile.TILE_HEIGHT);
        board.getEntityManager().getPlayer().move();

        //move NOT success - player get stuck right next to the wall
        int tileUpY = (int)(oldY / Tile.TILE_HEIGHT) - 1;
        Player player = board.getEntityManager().getPlayer();
        //expectedY is value of x coordinates right next to the wall
        Float expectedY = (float)tileUpY * Tile.TILE_HEIGHT + player.getBounds().height + player.getBounds().y;
        Assertions.assertEquals(expectedY, board.getEntityManager().getPlayer().getY());
    }

    @Test
    public void moveDownToGrassTest(){
        float oldX = board.getEntityManager().getPlayer().getX();
        float oldY = board.getEntityManager().getPlayer().getY();

        //MOVING LEFT ON GRASS TILE
        //check if tile down is grass
        Assertions.assertEquals(0, board.getTile((int)(oldX / Tile.TILE_WIDTH), (int)(oldY / Tile.TILE_HEIGHT) + 1).getId());
        //move to the center of tile down
        board.getEntityManager().getPlayer().setyMove(+Tile.TILE_HEIGHT);
        board.getEntityManager().getPlayer().move();

        //move success
        Assertions.assertEquals(oldY + Tile.TILE_HEIGHT, board.getEntityManager().getPlayer().getY());
    }
}
