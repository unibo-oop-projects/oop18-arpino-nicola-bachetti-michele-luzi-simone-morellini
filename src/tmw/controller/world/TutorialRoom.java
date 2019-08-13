package tmw.controller.world;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.controller.entities.EntityController;
import tmw.controller.item.AbstractItemController;
import tmw.controller.item.ItemControllerImpl;
import tmw.model.Obstacle;
import tmw.model.Trigger;
import tmw.model.item.Item;
import tmw.model.item.consumable.ConsumableItemImpl;
import tmw.model.entities.Enemy;
import tmw.model.item.consumable.ConsumableItemType;
import tmw.model.item.equipment.EquipmentImpl;
import tmw.model.item.equipment.EquipmentType;
import tmw.model.item.powerup.SugarCanePowerUp;
import tmw.model.item.powerup.WhiteSugarPowerUp;
import tmw.model.world.GameWorld;

/**
 * Class to represent the room of the tutorial, where the entities that populate
 * it are created.
 * <p>
 * Implementation of {@link WorldDispenser}
 */
public class TutorialRoom implements WorldDispenser {

    private final WorldController worldController;
    private final CopyOnWriteArrayList<EntityController<? extends Enemy>> entities = new CopyOnWriteArrayList<EntityController<? extends Enemy>>();
    private final CopyOnWriteArrayList<AbstractItemController> items = new CopyOnWriteArrayList<AbstractItemController>();
    private final List<Obstacle> obstacles = new ArrayList<>();
    private final CopyOnWriteArrayList<Trigger> triggers = new CopyOnWriteArrayList<Trigger>();
    private final Dimension2D gameRes;

    private static final P2d STELLE_POSITION_1 = new P2d(200, 100);
    private static final P2d STELLE_POSITION_2 = new P2d(100, 400);
    private static final P2d ABBRACCIO_POSITION_1 = new P2d(200, 400);
    private static final P2d ABBRACCIO_POSITION_2 = new P2d(500, 300);
    private static final P2d LACTOSE_FREE_POSITION = new P2d(600, 400);
    private static final P2d SKIMMED_POSITION = new P2d(300, 200);
    private static final P2d WHOLE_POSITION = new P2d(400, 200);
    private static final P2d CHOCOLATE_POSITION = new P2d(150, 200);
    private static final P2d COFFEE_POSITION = new P2d(350, 100);
    private static final P2d SUGAR_POSITION = new P2d(350, 500);
    private static final P2d SUGAR_CANE_POSITION = new P2d(150, 300);
    private static final int TRIGGER1 = 300;

    /**
     * @param worldController The controller of the world
     */
    public TutorialRoom(final WorldController worldController) {
        this.worldController = worldController;
        this.gameRes = worldController.getView().getGameRes();
    }

    private void createEntities() {
        //        this.entities.add(new EnemyController(worldController, GameFactoryImpl.getInstance()
        //                .createAbbraccio(ABBRACCIO_POSITION_1, new V2d(0, 0), worldController.getView().getGameRes())));
        //        this.entities.add(new EnemyController(worldController, GameFactoryImpl.getInstance()
        //                .createAbbraccio(ABBRACCIO_POSITION_2, new V2d(0, 0), worldController.getView().getGameRes())));
        //        this.entities.add(new EnemyController(worldController,
        //                new StelleEntityImpl(STELLE_POSITION_1, new V2d(0, 0), worldController.getView().getGameRes())));
        //        this.entities.add(new EnemyController(worldController,
        //                new StelleEntityImpl(STELLE_POSITION_2, new V2d(0, 0), worldController.getView().getGameRes())));
        this.items.add(new ItemControllerImpl<ConsumableItemImpl>(
                new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK, SKIMMED_POSITION, this.gameRes),
                worldController));
        this.items.add(new ItemControllerImpl<Item>(
                new ConsumableItemImpl(ConsumableItemType.LACTOSE_FREE_MILK, LACTOSE_FREE_POSITION, this.gameRes),
                worldController));
        this.items.add(new ItemControllerImpl<Item>(
                new ConsumableItemImpl(ConsumableItemType.WHOLE_MILK, WHOLE_POSITION, this.gameRes), worldController));
        this.items.add(new ItemControllerImpl<Item>(
                new EquipmentImpl(EquipmentType.CHOCOLATE, CHOCOLATE_POSITION, this.gameRes), worldController));
        this.items.add(new ItemControllerImpl<Item>(
                new EquipmentImpl(EquipmentType.COFFEE, COFFEE_POSITION, this.gameRes), worldController));
        this.items.add(
                new ItemControllerImpl<Item>(new WhiteSugarPowerUp(SUGAR_POSITION, this.gameRes), worldController));
        this.items.add(
                new ItemControllerImpl<Item>(new SugarCanePowerUp(SUGAR_CANE_POSITION, this.gameRes), worldController));

        this.triggers.add(new Trigger(TRIGGER1, this.worldController.getView().getGameRes()) {
            @Override
            public void activateTrigger() {
                return;
            }
        });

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
    public CopyOnWriteArrayList<EntityController<? extends Enemy>> getEntities() {
        return this.entities;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CopyOnWriteArrayList<AbstractItemController> getItems() {
        return this.items;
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
