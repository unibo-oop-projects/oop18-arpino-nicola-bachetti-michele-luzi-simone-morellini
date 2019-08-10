package tmw.controller.world;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.entities.EnemyController;
import tmw.controller.entities.EntityController;
import tmw.model.item.Item;
import tmw.model.GameFactoryImpl;
import tmw.model.Obstacle;
import tmw.model.entities.Enemy;
import tmw.model.entities.StelleEntityImpl;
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
    private List<Obstacle> obstacles = new ArrayList<>();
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

        this.entities.add(new EnemyController(worldController, GameFactoryImpl.getInstance()
                .createAbbraccio(new P2d(200, 200), new V2d(0, 0), worldController.getView().getGameRes())));
        this.entities.add(new EnemyController(worldController, GameFactoryImpl.getInstance()
                .createAbbraccio(new P2d(500, 100), new V2d(0, 0), worldController.getView().getGameRes())));
        this.entities.add(new EnemyController(worldController, GameFactoryImpl.getInstance()
                .createAbbraccio(new P2d(700, 0), new V2d(0, 0), worldController.getView().getGameRes())));
//        this.entities.add(new AbbraccioController(worldController, new P2d(0, 0)));
//        this.entities.add(new AbbraccioController(worldController, new P2d(500, 0)));
        // this.equipments.put(new EquipmentImpl(EquipmentType.COFFEE, null), new
        // P2d(200, 200));

        Enemy e = new StelleEntityImpl(new P2d(500, 100), new V2d(0, 0), worldController.getView().getGameRes());
        this.entities.add(new EnemyController(worldController, e));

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

    @Override
    public final List<Obstacle> getObstacles() {
        return this.obstacles;
    }

}
