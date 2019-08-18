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
import tmw.model.BaseGameObject;
import tmw.model.EscapeDoor;
import tmw.model.GameFactoryImpl;
import tmw.model.Trigger;
import tmw.model.entities.Enemy;
import tmw.model.world.GameWorld;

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
    private static final P2d BOSS_POS = new P2d(2, 200);
    private static final Dimension2D MAPPROPORTIONS = new Dimension2D(800, 600);
    private static final P2d OBS1 = new P2d(400, 232);
    private static final P2d OBS2 = new P2d(600, 500);
    private static final P2d OBS3 = new P2d(50, 300);
    private static final P2d OBS4 = new P2d(400, 50);

    /**
     * Public constructor.
     * 
     * @param worldController {@link WorldController} world controller reference
     */
    public BossRoom(final WorldController worldController) {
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
        this.entities.add(new EnemyController(worldController,
                GameFactoryImpl.getInstance().createBoss(BOSS_POS, new V2d(0, 0), this.gameRes)));

    }

    private P2d propDimention(final double x, final double y) {
        return new P2d(x * this.gameRes.getWidth() / MAPPROPORTIONS.getWidth(),
                y * this.gameRes.getHeight() / MAPPROPORTIONS.getHeight());

    }
}
