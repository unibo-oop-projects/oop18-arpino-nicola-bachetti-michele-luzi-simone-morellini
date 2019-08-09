package tmw.test.world;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.Test;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.shape.Rectangle;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.GameFactory;
import tmw.model.entities.MilkEntity;
import tmw.model.world.GameWorld;
import tmw.model.world.LevelOne;

/**
 * This class is the test class for the gameWorld.
 * 
 * @version 1.0
 */

public class TestWorld {

    // UTILS

    /**
     * Utilities to initialize test.
     *
     * @return
     */
    private GameWorld init() {
        return new LevelOne(new Rectangle(800, 600));
    }

    // TESTS

    /**
     * Initially world should be empty.
     */
    @Test
    public void testInitialConditions() {
        GameWorld w = init();
        assertTrue(w.getEnemies().isEmpty());
        assertTrue(!w.getPlayer().isPresent());
        assertTrue(!w.getPlayerPosition().isPresent());
        assertTrue(w.getObstacles().isEmpty());
        assertTrue(w.getItems().isEmpty());
    }

    @Test
    public void testPlayer() {
        GameWorld w = init();

        w.insertPlayer((MilkEntity) GameFactory.getInstance().createMilk(new P2d(0, 0), new V2d(0, 0),
                new Dimension2D(800, 600)));

        assertTrue(w.getPlayer().isPresent());
        assertTrue(w.getPlayerPosition().isPresent());

        assertTrue(w.getWorldArea().contains(
                new Point2D(w.getPlayer().get().getCurrentPos().getX(), w.getPlayer().get().getCurrentPos().getY())));

        w.getPlayer().get().setPos(new P2d(100000, 100000));

        assertFalse(w.getWorldArea().contains(
                new Point2D(w.getPlayer().get().getCurrentPos().getX(), w.getPlayer().get().getCurrentPos().getY())));

    }

}
