package tmw.controller.world;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.entities.BossController;
import tmw.controller.entities.EnemyController;
import tmw.controller.entities.EntityController;
import tmw.controller.item.AbstractItemController;
import tmw.model.GameFactoryImpl;
import tmw.model.Obstacle;
import tmw.model.Trigger;
import tmw.model.entities.BossEntityImpl;
import tmw.model.entities.Enemy;
import tmw.model.entities.StelleEntityImpl;
import tmw.model.world.GameWorld;

/**
 * This class implements {@link WorldDispenser} so it's a specific strategy
 * operation. Multiple gameRooms made up a gameLevel. Each room is different
 * from another one tanks to ceateEntities method.
 * 
 * This class represents first room of the game.
 * 
 * @version 1.2
 *
 */
public class Room implements WorldDispenser {

    private final WorldController worldController;
    private final CopyOnWriteArrayList<EntityController<? extends Enemy>> entities = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<AbstractItemController> items = new CopyOnWriteArrayList<AbstractItemController>();
    private final List<Obstacle> obstacles = new ArrayList<Obstacle>();
    private final CopyOnWriteArrayList<Trigger> triggers = new CopyOnWriteArrayList<Trigger>();

    /**
     * Public constructor.
     * 
     * @param worldController {@link WorldController} world controller reference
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

//        this.entities.add(new EnemyController(worldController, GameFactoryImpl.getInstance()
//                .createAbbraccio(new P2d(500, 100), new V2d(0, 0), worldController.getView().getGameRes())));
//        this.entities.add(new EnemyController(worldController, GameFactoryImpl.getInstance()
//                .createAbbraccio(new P2d(700, 0), new V2d(0, 0), worldController.getView().getGameRes())));
//
//        this.items.add(new ConsumableItemControllerImpl(new P2d(200, 400), ConsumableItemType.LACTOSE_FREE_MILK,
//                worldController));
//
//        this.items.add(new EquipmentItemControllerImpl(new P2d(300, 300), EquipmentType.COFFEE, worldController));
//
//        this.items.add(new SugarCaneControllerImpl(new P2d(300, 350), worldController));
//
//        Enemy e = new StelleEntityImpl(new P2d(500, 100), new V2d(0, 0),
//        worldController.getView().getGameRes());
        this.entities.add(new EnemyController(worldController,
                new StelleEntityImpl(new P2d(500, 100), new V2d(0, 0), worldController.getView().getGameRes())));

        this.entities.add(new BossController(worldController, new BossEntityImpl(new P2d(200, 400), new V2d(0,0), worldController.getView().getGameRes())));
    }

    @Override
    public final void populateWorld(final GameWorld world) {

        this.createEntities();
        world.populateWorld(entities, items);
    }

    @Override
    public final CopyOnWriteArrayList<EntityController<? extends Enemy>> getEntities() {
        return new CopyOnWriteArrayList<>(this.entities);
    }

    @Override
    public final CopyOnWriteArrayList<AbstractItemController> getItems() {
        return new CopyOnWriteArrayList<AbstractItemController>(this.items);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Obstacle> getObstacles() {
        return this.obstacles;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CopyOnWriteArrayList<Trigger> getTriggers() {
        return this.triggers;
    }
}
