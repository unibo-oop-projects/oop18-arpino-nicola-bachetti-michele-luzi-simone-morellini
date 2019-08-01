package tmw.controller.world;

import tmw.model.world.GameWorld;

/**
 * This class represents the Context in which strategy 
 * should be applied.
 * 
 * @author Nicola Arpino
 * @version 1.0
 */

public class WorldInitializer {

	private WorldPopulation populator;
	
	public WorldInitializer(WorldPopulation populator) {
		
		this.populator = populator;
	}
	
	public void execute(GameWorld world) {
		this.populator.populateWorld(world);
	}

}
