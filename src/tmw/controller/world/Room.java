package tmw.controller.world;

import java.util.ArrayList;
import java.util.List;

import javafx.geometry.Point2D;
import tmw.common.P2d;
import tmw.controller.entities.AbbraccioController;
import tmw.controller.entities.EntityController;
import tmw.controller.entities.StelleController;
import tmw.model.world.GameWorld;

/**
 * This class implements {@link WorldDispenser} so it's a specific 
 * strategy operation. Multiple gameRooms made up a gameLevel. 
 * Each room is different from another one tanks to ceateEntities method.
 * 
 * @author Nicola Arpino
 * @version 1.2
 *
 */
public class Room implements WorldDispenser{

	private WorldController worldController;
	private List<EntityController> entities = new ArrayList<EntityController>();
//	private List<Obstacles> obstacles = new ArrayList<Obstacles>();
//  private List<Item> items = new ArrayList<Item>();
	
	
	/**
	 * This method insert entities in world. Each room
	 * should have different entities.
	 */
	
	public Room(WorldController worldController) {
		this.worldController = worldController;
	}
	
	private void createEntities() {
		this.entities.add(new AbbraccioController(worldController, new P2d(0,0)));
	}
	
	@Override
	public void populateWorld(GameWorld world) {
	
		this.createEntities();
		world.populateWorld(entities);
	}
	
	@Override
	public List<EntityController> getEntities() {
		return this.entities;
	}

}
