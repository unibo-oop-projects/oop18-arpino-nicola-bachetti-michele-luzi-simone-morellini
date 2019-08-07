package tmw.controller.world;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import tmw.common.P2d;
import tmw.controller.entities.AbbraccioController;
import tmw.controller.entities.EntityController;
import tmw.model.item.AbstractTemporaryItem;
import tmw.model.item.equipment.EquipmentImpl;
import tmw.model.item.equipment.EquipmentType;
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
	private CopyOnWriteArrayList<EntityController> entities = new CopyOnWriteArrayList<EntityController>();
	private Map<AbstractTemporaryItem, P2d> equipments = new HashMap<AbstractTemporaryItem, P2d>();
//	private List<Obstacles> obstacles = new ArrayList<Obstacles>();
	
	
	/**
	 * This method insert entities in world. Each room
	 * should have different entities.
	 */
	
	public Room(WorldController worldController) {
		this.worldController = worldController;
	}
	
	private void createEntities() {
		this.entities.add(new AbbraccioController(worldController, new P2d(0,0)));
		this.entities.add(new AbbraccioController(worldController, new P2d(500,0)));
		this.equipments.put(new EquipmentImpl(EquipmentType.COFFEE, null), new P2d(200, 200));
		for(int i=0; i<1; i++) {
			this.entities.add(new StelleController(worldController, new P2d(i,i)));
		}
	}
	
	@Override
	public void populateWorld(GameWorld world) {
	
		this.createEntities();
		world.populateWorld(entities, equipments);
	}
	
	@Override
	public CopyOnWriteArrayList<EntityController> getEntities() {
		return this.entities;
	}

}
