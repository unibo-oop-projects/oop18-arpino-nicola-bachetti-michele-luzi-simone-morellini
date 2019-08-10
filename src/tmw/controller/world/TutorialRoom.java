package tmw.controller.world;

import java.util.concurrent.CopyOnWriteArrayList;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.entities.EnemyController;
import tmw.controller.entities.EntityController;
import tmw.controller.item.AbstractItemController;
import tmw.controller.item.ConsumableItemControllerImpl;
import tmw.controller.item.EquipmentItemControllerImpl;
import tmw.model.GameFactory;
import tmw.model.entities.StelleEntityImpl;
import tmw.model.item.consumable.ConsumableItemType;
import tmw.model.item.equipment.EquipmentType;
import tmw.model.world.GameWorld;

/**
 * Class to represent the room of the tutorial, where the entities that populate
 * it are created.
 * <p>
 * Implementation of {@link WorldDispenser}
 */
public class TutorialRoom implements WorldDispenser {

    private final WorldController worldController;
    private final CopyOnWriteArrayList<EntityController> entities = new CopyOnWriteArrayList<EntityController>();
    private final CopyOnWriteArrayList<AbstractItemController> items = new CopyOnWriteArrayList<AbstractItemController>();

    private static final P2d STELLE_POSITION_1 = new P2d(200, 100);
    private static final P2d STELLE_POSITION_2 = new P2d(100, 400);
    private static final P2d ABBRACCIO_POSITION_1 = new P2d(200, 400);
    private static final P2d ABBRACCIO_POSITION_2 = new P2d(500, 300);
    private static final P2d LACTOSE_FREE_POSITION = new P2d(600, 400);
    private static final P2d SKIMMED_POSITION = new P2d(300, 200);
    private static final P2d WHOLE_POSITION = new P2d(400, 200);
    private static final P2d CHOCOLATE_POSITION = new P2d(150, 200);
    private static final P2d COFFEE_POSITION = new P2d(350, 100);
//    private static final P2d SUGAR_POSITION = new P2d(350, 500);

    /**
     * @param worldController The controller of the world
     */
    public TutorialRoom(final WorldController worldController) {
        this.worldController = worldController;
    }

    private void createEntities() {
        this.entities.add(new EnemyController(worldController, new GameFactory().createAbbraccio(ABBRACCIO_POSITION_1,
                new V2d(0, 0), worldController.getView().getGameRes())));
        this.entities.add(new EnemyController(worldController, new GameFactory().createAbbraccio(ABBRACCIO_POSITION_2,
                new V2d(0, 0), worldController.getView().getGameRes())));
        this.entities.add(new EnemyController(worldController,
                new StelleEntityImpl(STELLE_POSITION_1, new V2d(0, 0), worldController.getView().getGameRes())));
        this.entities.add(new EnemyController(worldController,
                new StelleEntityImpl(STELLE_POSITION_2, new V2d(0, 0), worldController.getView().getGameRes())));
        this.items.add(
                new ConsumableItemControllerImpl(SKIMMED_POSITION, ConsumableItemType.SKIMMED_MILK, worldController));
        this.items.add(new ConsumableItemControllerImpl(LACTOSE_FREE_POSITION, ConsumableItemType.LACTOSE_FREE_MILK,
                worldController));
        this.items
                .add(new ConsumableItemControllerImpl(WHOLE_POSITION, ConsumableItemType.WHOLE_MILK, worldController));
        this.items.add(new EquipmentItemControllerImpl(CHOCOLATE_POSITION, EquipmentType.CHOCOLATE, worldController));
        this.items.add(new EquipmentItemControllerImpl(COFFEE_POSITION, EquipmentType.COFFEE, worldController));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void populateWorld(final GameWorld world) {
        this.createEntities();
        world.populateWorld(entities, items);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CopyOnWriteArrayList<EntityController> getEntities() {
        return this.entities;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CopyOnWriteArrayList<AbstractItemController> getItems() {
        return this.items;
    }

}
