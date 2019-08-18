package tmw.controller.world;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.entities.EnemyController;
import tmw.controller.entities.EntityController;
import tmw.controller.item.AbstractItemController;
import tmw.controller.item.ItemControllerImpl;
import tmw.model.BaseGameObject;
import tmw.model.EscapeDoor;
import tmw.model.Obstacle;
import tmw.model.Trigger;
import tmw.model.entities.AbbraccioEntityImpl;
import tmw.model.entities.Enemy;
import tmw.model.entities.StelleEntityImpl;
import tmw.model.item.Item;
import tmw.model.item.equipment.Equipment;
import tmw.model.item.equipment.EquipmentType;
import tmw.model.item.powerup.SugarCanePowerUp;
import tmw.model.world.GameWorld;
import utilities.Rooms;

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
public class Room1 implements WorldDispenser {

    private final WorldController worldController;
    private final CopyOnWriteArrayList<EntityController<? extends Enemy>> entities = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<AbstractItemController> items = new CopyOnWriteArrayList<AbstractItemController>();
    private final List<BaseGameObject> obstacles = new ArrayList<>();
    private final CopyOnWriteArrayList<Trigger> triggers = new CopyOnWriteArrayList<Trigger>();
    private final EscapeDoor door;
    private final Dimension2D gameRes;
    private final Rooms type = Rooms.ROOM1;

    private static final Dimension2D MAPPROPORTIONS = new Dimension2D(800, 600);
    private static final P2d ABBRACCIO = new P2d(350, 500);

    /**
     * Public constructor.
     * 
     * @param worldController {@link WorldController} world controller reference
     */
    public Room1(final WorldController worldController) {
        this.worldController = worldController;
        this.gameRes = worldController.getView().getGameRes();
        this.door = new EscapeDoor(new P2d(10, 10), this.gameRes);
    }

    private void createEntities() {

        this.items.add(
                new ItemControllerImpl<Item>(new SugarCanePowerUp(new P2d(500, 300), this.gameRes), worldController));

        this.entities.add(new EnemyController(this.worldController,
                new AbbraccioEntityImpl(
                        new P2d(ABBRACCIO.getX() * this.gameRes.getWidth() / MAPPROPORTIONS.getWidth(),
                                ABBRACCIO.getY() * this.gameRes.getHeight() / MAPPROPORTIONS.getHeight()),
                        new V2d(0, 0), this.gameRes)));
        this.entities.add(new EnemyController(worldController,
                new StelleEntityImpl(new P2d(400, 400), new V2d(0, 0), this.gameRes)));
        this.obstacles.add(new Obstacle(new P2d(250, 250), this.gameRes));

        this.items.add(new ItemControllerImpl<Item>(
                new Equipment(EquipmentType.CHOCOLATE, new P2d(400, 450), this.gameRes), worldController));
    }

    @Override
    public final void populateWorld(final GameWorld world) {

        this.createEntities();
        world.populateWorld(entities, items);
    }

    @Override
    public final CopyOnWriteArrayList<EntityController<? extends Enemy>> getEntities() {
        return this.entities;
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

    /**
     * {@inheritDoc}
     */
    @Override
    public EscapeDoor getEscapeDoor() {
        return this.door;
    }

}
