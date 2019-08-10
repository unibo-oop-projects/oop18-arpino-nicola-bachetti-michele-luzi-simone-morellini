package tmw.controller.world;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import tmw.common.P2d;
import tmw.controller.entities.AbbraccioController;
import tmw.controller.entities.EntityController;
import tmw.controller.entities.StelleController;
import tmw.model.item.Item;
import tmw.model.world.GameWorld;

/**
 * Class to represent the room of the tutorial, where the entities that populate
 * it are created.
 * <p>
 * Implementation of {@link WorldDispenser}
 */
public class TutorialRoom implements WorldDispenser {

    private final WorldController worldController;
    private CopyOnWriteArrayList<EntityController> entities = new CopyOnWriteArrayList<EntityController>();
    private Map<Item, P2d> items = new HashMap<Item, P2d>();

    private static final P2d STELLE_POSITION = new P2d(100, 100);
    private static final P2d ABBRACCIO_POSITION = new P2d(200, 400);

    /**
     * @param worldController The controller of the world
     */
    public TutorialRoom(final WorldController worldController) {
        this.worldController = worldController;
    }

    private void createEntities() {
        this.entities.add(new StelleController(worldController, STELLE_POSITION));
        this.entities.add(new AbbraccioController(worldController, ABBRACCIO_POSITION));
//        this.items.put(new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK, new P2d(100, 100),
//                worldController.getView().getGameRes()), new P2d(100, 100));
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

}
