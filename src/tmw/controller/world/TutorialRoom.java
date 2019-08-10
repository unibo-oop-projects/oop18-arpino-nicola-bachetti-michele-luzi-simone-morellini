package tmw.controller.world;

import java.util.concurrent.CopyOnWriteArrayList;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.entities.EnemyController;
import tmw.controller.entities.EntityController;
import tmw.controller.item.AbstractItemController;
import tmw.controller.item.ConsumableItemControllerImpl;
import tmw.model.GameFactory;
import tmw.model.entities.StelleEntityImpl;
import tmw.model.item.consumable.ConsumableItemType;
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

    private static final P2d STELLE_POSITION = new P2d(100, 100);
    private static final P2d ABBRACCIO_POSITION = new P2d(200, 400);
    private static final P2d LACTOSE_FREE_POSITION = new P2d(600, 800);

    /**
     * @param worldController The controller of the world
     */
    public TutorialRoom(final WorldController worldController) {
        this.worldController = worldController;
    }

    private void createEntities() {
        this.entities.add(new EnemyController(worldController, new GameFactory().createAbbraccio(ABBRACCIO_POSITION,
                new V2d(0, 0), worldController.getView().getGameRes())));
        this.entities.add(new EnemyController(worldController,
                new StelleEntityImpl(STELLE_POSITION, new V2d(0, 0), worldController.getView().getGameRes())));
        this.items.add(new ConsumableItemControllerImpl(LACTOSE_FREE_POSITION, ConsumableItemType.LACTOSE_FREE_MILK,
                worldController));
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
