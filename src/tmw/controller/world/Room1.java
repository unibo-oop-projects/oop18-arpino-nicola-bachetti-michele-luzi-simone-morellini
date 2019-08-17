package tmw.controller.world;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.entities.BossController;
import tmw.controller.entities.EnemyController;
import tmw.controller.entities.EntityController;
import tmw.controller.item.AbstractItemController;
import tmw.controller.item.ItemControllerImpl;
import tmw.model.BaseGameObject;
import tmw.model.EscapeDoor;
import tmw.model.GameFactoryImpl;
import tmw.model.Obstacle;
import tmw.model.Trigger;
import tmw.model.entities.Enemy;
import tmw.model.item.Item;
import tmw.model.item.equipment.Equipment;
import tmw.model.item.equipment.EquipmentType;
import tmw.model.world.GameWorld;

/**
 * This class implements {@link WorldDispenser}, represents room n2 of the game.
 * Check {@link Room} for better description.
 *
 */
public class Room1 implements WorldDispenser {

    private final WorldController worldController;
    private final CopyOnWriteArrayList<EntityController<? extends Enemy>> entities = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<AbstractItemController> items = new CopyOnWriteArrayList<AbstractItemController>();
    private final List<BaseGameObject> obstacles = new ArrayList<>();
    private final CopyOnWriteArrayList<Trigger> triggers = new CopyOnWriteArrayList<Trigger>();
    private final EscapeDoor door;
    private final Dimension2D gameRes;

    /**
     * Public constructor.
     * 
     * @param worldController {@link WorldController} world controller reference
     */
    public Room1(final WorldController worldController) {
        this.worldController = worldController;

        this.gameRes = worldController.getView().getGameRes();
        this.door = new EscapeDoor(new P2d(10, 10), this.gameRes);
        this.obstacles.add(door);
    }

    private void createEntities() {

        this.entities.add(new EnemyController(worldController, GameFactoryImpl.getInstance()
                .createAbbraccio(new P2d(2, 200), new V2d(0, 0), worldController.getView().getGameRes())));

        this.entities.add(new BossController(worldController, GameFactoryImpl.getInstance()
                .createBoss(new P2d(100, 200), new V2d(0, 0), worldController.getView().getGameRes())));

        this.items.add(new ItemControllerImpl<Item>(
                new Equipment(EquipmentType.CHOCOLATE, new P2d(290, 100), this.gameRes), worldController));
    }

    @Override
    public final CopyOnWriteArrayList<EntityController<? extends Enemy>> getEntities() {
        return this.entities;
    }

    @Override
    public final void populateWorld(final GameWorld world) {

        this.createEntities();
        world.populateWorld(entities, items);
    }

    @Override
    public final CopyOnWriteArrayList<AbstractItemController> getItems() {
        return this.items;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<BaseGameObject> getObstacles() {
        return this.obstacles;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CopyOnWriteArrayList<Trigger> getTriggers() {
        return this.triggers;
    }
    
    @Override
    public EscapeDoor getEscapeDoor() {
        return this.door;
    }

}
