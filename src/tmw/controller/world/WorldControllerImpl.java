package tmw.controller.world;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

import javafx.application.Platform;
import javafx.scene.Scene;
import tmw.common.P2d;
import tmw.controller.camera.CameraController;
import tmw.controller.camera.CameraControllerImpl;
import tmw.controller.entities.BulletController;
import tmw.controller.entities.EntityController;
import tmw.controller.entities.MilkController;
import tmw.controller.entities.MilkControllerImpl;
import tmw.controller.entities.MilkController;
import tmw.controller.hud.HudController;
import tmw.controller.hud.HudControllerImpl;
import tmw.controller.input.PlayerInputControllerImpl;
import tmw.model.Obstacle;
import tmw.model.entities.BulletEntity;
import tmw.model.entities.Enemy;
import tmw.model.entities.MilkEntity;
import tmw.model.inventory.InventoryImpl;
import tmw.model.world.AbstractWorld;
import tmw.view.level.AbstractLevelView;
import tmw.view.level.CameraEvents;

/**
 * This class implements {@link WorldController}.
 * 
 * @version 1.3
 */

public class WorldControllerImpl implements WorldController {

    private int score;
    private final AbstractWorld world;
    private final AbstractLevelView levelView;
    private HudController hudController;
    private CameraController cameraController;
    private MilkController playerController;
    private Optional<WorldInitializer> initializer = Optional.empty();
    private CopyOnWriteArrayList<EntityController> entitiesLoaded = new CopyOnWriteArrayList<EntityController>();
    private CopyOnWriteArrayList<EntityController> bullets = new CopyOnWriteArrayList<EntityController>();
    private List<Obstacle> obstacles = new ArrayList<>();

    /**
     * Public constructor.
     * 
     * @param world     world reference
     * @param levelView world view reference
     */
    public WorldControllerImpl(final AbstractWorld world, final AbstractLevelView levelView) {
        this.world = world;
        this.levelView = levelView;

    }

    @Override
    public void init() {

        if (this.initializer.isPresent()) {
            this.initializer.get().execute(getGameWorld());
            this.hudController = new HudControllerImpl(this);
            this.levelView.setHud(this.hudController.getHud());
            this.cameraController = new CameraControllerImpl(levelView.getCamera(), this.levelView.getHud(),
                    this.levelView.getGameRes());
        }
    }

    @Override
    public void update(Observable o, Object arg) {
        if (arg instanceof Integer) {
            this.incrementScore(((Integer) arg).intValue());
        }

        if (arg.equals(CameraEvents.ZOOM)) {
            this.cameraController.zoomOnPlayer(0.5);
        }
    }

    @Override
    public AbstractWorld getGameWorld() {
        return this.world;
    }

    @Override
    public Scene getScene() {
        return this.levelView.getLevelScene();
    }

    @Override
    public void createPlayer() {
        this.playerController = new MilkControllerImpl(this, new P2d(100, 100),
                new PlayerInputControllerImpl(getView()), new InventoryImpl());
        this.world.insertPlayer((MilkEntity) this.playerController.getEntity());
    }

    @Override
    public void loadRoom(WorldDispenser room) {

        this.initializer = Optional.ofNullable(new WorldInitializer(room));
        this.entitiesLoaded = room.getEntities();
    }

    @Override
    public void updateEntities(double dt) {
        this.playerController.update(dt);
        this.bullets.forEach(b -> {
            b.update(dt);
        });
        
        entitiesLoaded.forEach(e -> {
            e.update(dt);
        });

        bullets.forEach(x -> {
            x.update(dt);
        });
    }

    @Override
    public void renderEntites() {

        Platform.runLater(new Runnable() {

            @Override
            public void run() {
                levelView.resetViewStack();
                playerController.draw();
                cameraController.followEntiy();
                bullets.forEach(b -> {
                    b.draw();
                });
                entitiesLoaded.forEach(e -> {
                    e.draw();
                });
                bullets.forEach(x -> {
                    x.draw();
                });
            }
        });
    }

    @Override
    public List<EntityController> getEntitiesLoaded() {
        return this.entitiesLoaded;
    }

    @Override
    public void removeEntityController(EntityController en) {
        if (this.entitiesLoaded.contains(en)) {
            if (en.getEntity() instanceof Enemy) {
                this.getGameWorld().removeEnemy((Enemy) en.getEntity());
                this.entitiesLoaded.remove(en);
            }
        }
    }

    @Override
    public AbstractLevelView getView() {
        return this.levelView;
    }

    @Override
    public void incrementScore(int value) {
        this.score += value;
        // hud controller should display this new value
    }

    @Override
    public void addBullet(BulletController blt) {
        this.bullets.add(blt);
        this.getGameWorld().insertBullet((BulletEntity) blt.getEntity());
    }

    @Override
    public void removeBullet(BulletController blt) {
        if (this.bullets.contains(blt)) {
            this.getGameWorld().removeBullet((BulletEntity) blt.getEntity());
            this.bullets.remove(blt);
        }
    }

    @Override
    public int getActualScore() {
        return this.score;
    }

    @Override
    public HudController getHud() {
        return this.hudController;
    }

    @Override
    public MilkController getPlayer() {
        return this.playerController;
    }

    @Override
    public List<Obstacle> getObstacleLoaded() {
        return this.obstacles;
    }
}
