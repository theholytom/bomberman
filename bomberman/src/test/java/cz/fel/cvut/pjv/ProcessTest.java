package cz.fel.cvut.pjv;

import cz.fel.cvut.pjv.controller.Controller;
import cz.fel.cvut.pjv.controller.input.KeyManager;
import cz.fel.cvut.pjv.model.Board;
import cz.fel.cvut.pjv.model.Game;
import cz.fel.cvut.pjv.model.entities.Bomb;
import cz.fel.cvut.pjv.model.tiles.Tile;
import cz.fel.cvut.pjv.view.Assets;
import cz.fel.cvut.pjv.view.GameCamera;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.awt.*;
import java.util.logging.Logger;

import static org.mockito.Mockito.when;

/**
 * Tests for the process of the game.
 */
public class ProcessTest {

    private Board board;

    private KeyManager keyManager;
    private GameCamera gameCamera;

    @Mock
    private Controller controller;

    @Mock
    private Game game;

    @BeforeEach
    public void prepare(){
        MockitoAnnotations.openMocks(this);
        Game.LOGGER = Logger.getLogger(Game.class.getName());
        Assets.init();
        board = new Board(controller, "src/main/resources/boards/test1.txt");
        when(controller.getBoard()).thenReturn(board);
        keyManager = new KeyManager();
        when(controller.getKeyManager()).thenReturn(keyManager);
        gameCamera = new GameCamera(controller, 0 , 0);
        when(controller.getGameCamera()).thenReturn(gameCamera);
        when(controller.getGame()).thenReturn(game);
    }

    @Test
    public void playerDieToBomb(){
        int playerLives = board.getEntityManager().getPlayer().getHealth();
        //take 3 steps right ( each time to the middle of the neighbour tile)
        for (int i = 0; i < 3; i++){
            board.getEntityManager().getPlayer().setxMove( + Tile.TILE_WIDTH);
            board.getEntityManager().getPlayer().move();
        }

        //simulate pressing 'b' key
        keyManager.setBomb(true);
//        tick player -> places bomb
        board.getEntityManager().getPlayer().tick();
        //assert that bomb is placed
        Assertions.assertEquals(1, board.getEntityManager().getBombs().size());
        //tick bomb till explosion
        Bomb b = board.getEntityManager().getBombs().get(0);
        for (int i = b.getTtl(); i >= 0; i--) {
            board.getEntityManager().tick();
        }
        board.getEntityManager().getPlayer().tick();


        //Assertions
        Assertions.assertFalse(board.getEntityManager().getPlayer().isAlive());
        Assertions.assertEquals(0, board.getEntityManager().getBombs().size());
    }

    @Test
    public void playerTakeBombCountBoost(){
        int plX =(int) board.getEntityManager().getPlayer().getX() / Tile.TILE_WIDTH;
        int plY =(int) board.getEntityManager().getPlayer().getY() / Tile.TILE_HEIGHT;
        //prepare board - place Bomb count boost in breakable wall 2 tiles beneath player
        Tile.extraBombBoost.setExtraBombX(1);
        Tile.extraBombBoost.setExtraBombY(4);

        Assertions.assertEquals(1, Tile.extraBombBoost.getExtraBombX());
        Assertions.assertEquals(4, Tile.extraBombBoost.getExtraBombY());
        Rectangle newBounds = new Rectangle(Tile.extraBombBoost.getExtraBombX() * Tile.TILE_WIDTH, Tile.extraBombBoost.getExtraBombY() * Tile.TILE_HEIGHT, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);
        board.setExtraBombBounds(newBounds);

        //take 2 steps down (each time to the middle of the neighbour tile)
        for (int i = 0; i < 2; i++){
            board.getEntityManager().getPlayer().setyMove(+Tile.TILE_HEIGHT);
            board.getEntityManager().getPlayer().move();
        }

        //simulate pressing 'b' key
        keyManager.setBomb(true);
        //tick player -> places bomb
        board.getEntityManager().getPlayer().tick();
        keyManager.setBomb(false);

        //take 2 steps back (up) (each time to the middle of the neighbour tile)
        for (int i = 0; i < 2; i++){
            //System.out.println("coords: " + (int)gameboard.getEntitiesManager().getPlayer().getX() / Tile.TILEWIDTH + " " + (int)gameboard.getEntitiesManager().getPlayer().getY() / Tile.TILEHEIGHT);
            board.getEntityManager().getPlayer().setyMove(-Tile.TILE_HEIGHT);
            board.getEntityManager().getPlayer().move();
        }

        //tick bomb till explosion
        Bomb b = board.getEntityManager().getBombs().get(0);
        for (int i = b.getTtl(); i >= 0; i--){
            board.getEntityManager().tick();
        }
        //stop player from moving
        board.getEntityManager().getPlayer().setyMove(0);
        //tick explosion till they expire
        for (int i = 30; i >= 0; i--){
                board.getEntityManager().tick();
        }
        //tick entity manager to register expire of explosion
        board.getEntityManager().tick();

        //take 3 steps down and pickup bomb count boost
        for (int i = 0; i < 3; i++){
            board.getEntityManager().getPlayer().setyMove(+Tile.TILE_HEIGHT);
            board.getEntityManager().getPlayer().move();
        }

        board.getEntityManager().getPlayer().pickUpBoost();
        //assert that no explosions are present
        Assertions.assertEquals(0, board.getEntityManager().getAllExplosions().size());

        //assert player's life not changed
        Assertions.assertTrue(board.getEntityManager().getPlayer().isAlive());

        //The player should be now able to place 2 bombs at the same time
        keyManager.setBomb(true);
        //tick player -> places bomb
        board.getEntityManager().getPlayer().tick();
        keyManager.setBomb(false);
        board.getEntityManager().getPlayer().tick();
        //take step up
        board.getEntityManager().getPlayer().setyMove(-Tile.TILE_HEIGHT);
        board.getEntityManager().getPlayer().move();
        //tick player -> places bomb
        keyManager.setBomb(true);
        board.getEntityManager().getPlayer().tick();
        keyManager.tick();

        //Assertions
        Assertions.assertEquals(2, board.getEntityManager().getPlayer().getBombsAvailable());
        //assert that two bombs are placed at the same time
        Assertions.assertEquals(2, board.getEntityManager().getBombs().size());
        //assert bomb positions
        Assertions.assertEquals(plX * Tile.TILE_WIDTH, board.getEntityManager().getBombs().get(0).getX());
        Assertions.assertEquals((plY + 3) * Tile.TILE_HEIGHT, board.getEntityManager().getBombs().get(0).getY());
        Assertions.assertEquals(plX * Tile.TILE_WIDTH, board.getEntityManager().getBombs().get(1).getX());
        Assertions.assertEquals((plY + 2) * Tile.TILE_HEIGHT, board.getEntityManager().getBombs().get(1).getY());
    }
}
