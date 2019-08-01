package tmw.controller.world;

import java.util.ArrayList;
import java.util.List;
import tmw.controller.entities.EntityController;
import tmw.model.world.GameWorld;

/**
 * This class implements {@link WorldPopulation} so it's a specific 
 * strategy operation. Multiple gameRooms made up a gameLevel. 
 * Each room is different from another one tanks to ceateEntities method.
 * 
 * @author Nico
 *
 */
public class Room implements WorldPopulation{

	private List<EntityController> entities = new ArrayList<EntityController>();
	//lista OSTACOLI
	
	/**
	 * This method insert entities in world. Each room
	 * should have different entities.
	 */
	private void createEntities() {

//		entities.add(new playerController(new player));
	}
	
	@Override
	public void populateWorld(GameWorld world) {
	
		this.createEntities();
		world.populateWorld(entities);
	}

}
