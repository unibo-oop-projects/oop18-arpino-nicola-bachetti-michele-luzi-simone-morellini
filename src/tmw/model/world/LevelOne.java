package tmw.model.world;

import javafx.scene.shape.Rectangle;
import tmw.controller.world.WorldDispenser;

/**
 * This class represents the first Level of the game. Level is made of multiple GameRooms
 * that basically are classes which implements {@link WorldDispenser}. 
 * 
 * @version 1.1
 *
 */
public class LevelOne extends AbstractWorld {

    /**
     * Public constructor.
     * 
     * @param area {@link Rectangle} represents dimension of world ( game world area )
     */
    public LevelOne(final Rectangle area) {
        super(area);
    }

}
