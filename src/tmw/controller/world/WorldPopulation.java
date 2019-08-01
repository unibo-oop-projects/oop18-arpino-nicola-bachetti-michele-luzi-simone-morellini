package tmw.controller.world;

import tmw.model.world.GameWorld;


/**
 * This class represents a tool to populate a gameWorld in order to
 * build different levels/gameRooms. It's also the strategy interface.
 * 
 * @author Nicola Arpino
 * @version 1.0
 */

@FunctionalInterface
public interface WorldPopulation {
	
	/**
	 * Method to insert entities in world
	 * 
	 * @param world 
	 */
	void populateWorld(GameWorld world);

}
