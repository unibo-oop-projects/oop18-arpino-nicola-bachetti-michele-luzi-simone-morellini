package tmw.controller.world;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import tmw.controller.entities.EntityController;
import tmw.model.Obstacle;
import tmw.model.world.GameWorld;

/**
 * This class represents a tool to populate a gameWorld in order to build
 * different levels/gameRooms. It's also the strategy interface.
 * 
 * @version 1.1
 */

public interface WorldDispenser {

    /**
     * Method to insert entities in world.
     * 
     * @param world world reference
     */
    void populateWorld(GameWorld world);

    /**
     * Getter for entities in world.
     * 
     * @return list of entities
     */
    CopyOnWriteArrayList<EntityController> getEntities();

    /**
     * Getters for the obstacles in the world.
     * 
     * @return list of obstacles
     */
    List<Obstacle> getObstacles();

}
