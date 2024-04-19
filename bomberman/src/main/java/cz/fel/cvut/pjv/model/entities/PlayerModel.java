package cz.fel.cvut.pjv.model.entities;

import cz.fel.cvut.pjv.model.tiles.Bomb;
import cz.fel.cvut.pjv.model.tiles.Boost;

import java.io.Serializable;
import java.util.List;

public class PlayerModel extends EntityModel implements Serializable {

    int lives;
    int bombs;
    List<Bomb> bombList;
    List<Boost> boosts;

}
