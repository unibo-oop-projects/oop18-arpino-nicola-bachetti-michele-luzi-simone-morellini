package tmw.controller.world;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.entities.BossController;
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
import tmw.model.item.consumable.HealingItem;
import tmw.model.item.consumable.HealingItemType;
import tmw.model.item.equipment.Equipment;
import tmw.model.item.equipment.EquipmentType;
import tmw.model.item.powerup.SugarCanePowerUp;
import tmw.model.world.GameWorld;
import utilities.ProportionalPosUtils;

/**
 * This Class implements {@link WorldDispenser}, represent the boss room of the
 * game. Check {@link Room1} for better description.
 *
 */
public class BossRoom implements WorldDispenser {

    private final WorldController worldController;
    private final CopyOnWriteArrayList<EntityController<? extends Enemy>> entities = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<AbstractItemController> items = new CopyOnWriteArrayList<AbstractItemController>();
    private final List<BaseGameObject> obstacles = new ArrayList<>();
    private final CopyOnWriteArrayList<Trigger> triggers = new CopyOnWriteArrayList<Trigger>();
    private final Dimension2D gameRes;
    private final EscapeDoor door;
    private final P2d bossPosition;
    private static final P2d BOSS_POS = new P2d(400, 300);
    private static final P2d OBS1 = new P2d(400, 232);
    private static final P2d OBS2 = new P2d(600, 500);
    private static final P2d OBS3 = new P2d(50, 300);
    private static final P2d OBS4 = new P2d(400, 50);
    private static final P2d WHOLE = new P2d(350, 300);
    private static final P2d SUGAR_CANE = new P2d(50, 250);
    private static final P2d COFFEE = new P2d(200, 400);

    /**
     * Public constructor.
     * 
     * @param worldController {@link WorldController} world controller reference
     */
    public BossRoom(final WorldController worldController) {
        this.worldController = worldController;
        this.gameRes = worldController.getView().getGameRes();
        this.door = new EscapeDoor(new P2d(10, 10), this.gameRes);
        this.bossPosition = new P2d(this.worldController.getGameWorld().getWorldArea().getWidth() / 2,
                this.worldController.getGameWorld().getWorldArea().getHeight() / 2);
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
        this.entities.add(new BossController(worldController,
                GameFactoryImpl.getInstance().createBoss(BOSS_POS, new V2d(0, 0), this.gameRes)));
        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS1.getX(), OBS1.getY(), this.gameRes), this.gameRes));
        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS2.getX(), OBS2.getY(), this.gameRes), this.gameRes));
        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS3.getX(), OBS3.getY(), this.gameRes), this.gameRes));
        this.obstacles.add(new Obstacle(ProportionalPosUtils.propDimention(OBS4.getX(), OBS4.getY(), this.gameRes), this.gameRes));
        this.items.add(new ItemControllerImpl<Item>(
                new HealingItem(HealingItemType.WHOLE_MILK, ProportionalPosUtils.propDimention(WHOLE.getX(), WHOLE.getY(), this.gameRes), this.gameRes),
                worldController));
        this.items.add(new ItemControllerImpl<Item>(
                new SugarCanePowerUp(ProportionalPosUtils.propDimention(SUGAR_CANE.getX(), SUGAR_CANE.getY(), this.gameRes), this.gameRes),
                worldController));
        this.items.add(new ItemControllerImpl<Item>(
                new Equipment(EquipmentType.COFFEE, ProportionalPosUtils.propDimention(COFFEE.getX(), COFFEE.getY(), this.gameRes), this.gameRes),
                worldController));

    }

}

