package tmw.controller.world;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.controller.entities.AbbraccioController;
import tmw.controller.entities.EntityController;
import tmw.model.item.Item;
import tmw.model.item.equipment.EquipmentImpl;
import tmw.model.item.equipment.EquipmentType;
import tmw.controller.entities.StelleController;
import tmw.model.world.GameWorld;

/**
 * This class implements {@link WorldDispenser} so it's a specific strategy
 * operation. Multiple gameRooms made up a gameLevel. Each room is different
 * from another one tanks to ceateEntities method.
 * 
 * @version 1.2
 *
 */
public class Room implements WorldDispenser {

    private final WorldController worldController;
    private CopyOnWriteArrayList<EntityController> entities = new CopyOnWriteArrayList<EntityController>();
    private Map<Item, P2d> items = new HashMap<Item, P2d>();

    /**
     * This method insert entities in world. Each room should have different
     * entities.
     * 
     * @param worldController world controller reference
     */
    public Room(final WorldController worldController) {
        this.worldController = worldController;
    }

    private void createEntities() {
        this.entities.add(new AbbraccioController(worldController, new P2d(0, 0)));
        this.entities.add(new AbbraccioController(worldController, new P2d(500, 0)));
        this.items.put(new EquipmentImpl(EquipmentType.COFFEE, new P2d(200, 200), new Dimension2D(32, 32)), new P2d(200, 200));
        for (int i = 0; i < 1; i++) {
            this.entities.add(new StelleController(worldController, new P2d(i, i)));
        }
    }

    @Override
    public final void populateWorld(final GameWorld world) {

        this.createEntities();
        world.populateWorld(entities, items);
    }

    @Override
    public final CopyOnWriteArrayList<EntityController> getEntities() {
        return this.entities;
    }

}
