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
import tmw.model.item.consumable.HealingItem;
import tmw.model.item.consumable.HealingItemType;
import tmw.model.item.equipment.Equipment;
import tmw.model.item.equipment.EquipmentType;
import tmw.model.item.powerup.WhiteSugarPowerUp;
import tmw.model.world.GameWorld;
import utilities.ProportionalPosUtils;

/**
 * This class implements {@link WorldDispenser}, represents room n3 of the game.
 * Check {@link Room1} for better description.
 *
 */
public class Room3 implements WorldDispenser {

    private static final P2d ABBRACCIO1 = new P2d(750, 550);
    private static final P2d CHOCOLATE = new P2d(50, 100);
    private static final P2d WHOLE = new P2d(350, 300);
    private static final P2d WHITE_SUGAR = new P2d(100, 200);
    private static final P2d STELLA1 = new P2d(100, 350);
    private static final P2d STELLA2 = new P2d(350, 500);
    private static final P2d STELLA3 = new P2d(450, 150);
    private static final P2d STELLA4 = new P2d(600, 350);
    private static final P2d OBS1 = new P2d(150, 100);
    private static final P2d OBS2 = new P2d(50, 250);
    private static final P2d OBS3 = new P2d(82, 250);
    private static final P2d OBS4 = new P2d(200, 500);
    private static final P2d OBS5 = new P2d(350, 350);
    private static final P2d OBS6 = new P2d(500, 400);
    private static final P2d OBS7 = new P2d(500, 432);
    private static final P2d OBS8 = new P2d(500, 464);
    private static final P2d OBS9 = new P2d(650, 150);
    private static final P2d OBS10 = new P2d(650, 180);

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
    public Room3(final WorldController worldController) {
        this.worldController = worldController;
        this.gameRes = worldController.getView().getGameRes();
        this.door = new EscapeDoor(new P2d(10, 10), this.gameRes);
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
    public CopyOnWriteArrayList<Trigger> getTriggers() {
        return this.triggers;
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
    public EscapeDoor getEscapeDoor() {
        return this.door;
    }

    private void createEntities() {

        this.entities.add(new EnemyController(this.worldController, new AbbraccioEntityImpl(
                ProportionalPosUtils.propDimention(ABBRACCIO1.getX(), ABBRACCIO1.getY(), this.gameRes), new V2d(0, 0), this.gameRes)));
        this.entities.add(new EnemyController(this.worldController,
                new StelleEntityImpl(ProportionalPosUtils.propDimention(STELLA1.getX(), STELLA1.getY(), this.gameRes), new V2d(0, 0), this.gameRes)));
        this.entities.add(new EnemyController(this.worldController,
                new StelleEntityImpl(ProportionalPosUtils.propDimention(STELLA2.getX(), STELLA2.getY(), this.gameRes), new V2d(0, 0), this.gameRes)));
        this.entities.add(new EnemyController(this.worldController,
                new StelleEntityImpl(ProportionalPosUtils.propDimention(STELLA3.getX(), STELLA3.getY(), this.gameRes), new V2d(0, 0), this.gameRes)));
        this.entities.add(new EnemyController(this.worldController,
                new StelleEntityImpl(ProportionalPosUtils.propDimention(STELLA4.getX(), STELLA4.getY(), this.gameRes), new V2d(0, 0), this.gameRes)));

        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS1.getX(), OBS1.getY(), this.gameRes), this.gameRes));
        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS2.getX(), OBS2.getY(), this.gameRes), this.gameRes));
        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS3.getX(), OBS3.getY(), this.gameRes), this.gameRes));
        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS4.getX(), OBS4.getY(), this.gameRes), this.gameRes));
        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS5.getX(), OBS5.getY(), this.gameRes), this.gameRes));
        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS6.getX(), OBS6.getY(), this.gameRes), this.gameRes));
        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS7.getX(), OBS7.getY(), this.gameRes), this.gameRes));
        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS8.getX(), OBS8.getY(), this.gameRes), this.gameRes));
        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS9.getX(), OBS9.getY(), this.gameRes), this.gameRes));
        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS10.getX(), OBS10.getY(), this.gameRes), this.gameRes));

        this.items.add(new ItemControllerImpl<Item>(
                new HealingItem(HealingItemType.WHOLE_MILK, ProportionalPosUtils.propDimention(WHOLE.getX(), WHOLE.getY(), this.gameRes), this.gameRes),
                worldController));
        this.items.add(new ItemControllerImpl<Item>(
                new WhiteSugarPowerUp(ProportionalPosUtils.propDimention(WHITE_SUGAR.getX(), WHITE_SUGAR.getY(), this.gameRes), this.gameRes),
                worldController));
        this.items.add(new ItemControllerImpl<Item>(
                new Equipment(EquipmentType.CHOCOLATE, ProportionalPosUtils.propDimention(CHOCOLATE.getX(), CHOCOLATE.getY(), this.gameRes), this.gameRes),
                worldController));
    }


}
