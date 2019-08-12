package tmw.controller.world;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.entities.EnemyController;
import tmw.controller.entities.EntityController;
import tmw.controller.item.AbstractItemController;
import tmw.controller.item.ConsumableItemControllerImpl;
import tmw.controller.item.EquipmentItemControllerImpl;
import tmw.controller.item.SugarCaneControllerImpl;
import tmw.model.GameFactoryImpl;
import tmw.model.Obstacle;
import tmw.model.Trigger;
import tmw.model.entities.StelleEntityImpl;
import tmw.model.item.consumable.ConsumableItemType;
import tmw.model.item.equipment.EquipmentType;
import tmw.model.world.GameWorld;

/**
 * This class implements {@link WorldDispenser}, represents room n2 of the game.
 * Check {@link Room} for better description.
 *
 */
public class Room2 implements WorldDispenser {

    private final WorldController worldController;
    private final CopyOnWriteArrayList<EntityController> entities = new CopyOnWriteArrayList<EntityController>();
    private final CopyOnWriteArrayList<AbstractItemController> items = new CopyOnWriteArrayList<AbstractItemController>();
    private final List<Obstacle> obstacles = new ArrayList<Obstacle>();
    private final CopyOnWriteArrayList<Trigger> triggers = new CopyOnWriteArrayList<Trigger>();

    /**
     * Public constructor.
     * 
     * @param worldController {@link WorldController} world controller reference
     */
    public Room2(final WorldController worldController) {
        this.worldController = worldController;
    }

    @Override
    public void populateWorld(final GameWorld world) {

        this.createEntities();
        world.populateWorld(entities, items);
    }

    private void createEntities() {

        this.entities.add(new EnemyController(worldController, GameFactoryImpl.getInstance()
                .createAbbraccio(new P2d(200, 200), new V2d(0, 0), worldController.getView().getGameRes())));
    }

    @Override
    public final CopyOnWriteArrayList<EntityController> getEntities() {
        return new CopyOnWriteArrayList<EntityController>(this.entities);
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
