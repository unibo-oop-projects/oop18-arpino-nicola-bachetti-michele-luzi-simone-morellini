package tmw.model.world;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Optional;

import javafx.scene.shape.Rectangle;
import tmw.common.P2d;
import tmw.controller.entities.EntityController;
import tmw.model.GameEntity;
import tmw.model.entities.BulletEntity;
import tmw.model.entities.Enemy;
import tmw.model.entities.MilkEntity;
import tmw.model.item.Item;

/**
 * Game world abstract class which implements GameWorld interface. Should be
 * extended by each gameLevel.
 * 
 * @version 1.2
 */
public abstract class AbstractWorld extends Observable implements GameWorld {

    private final Rectangle worldArea;
    private final Map<Item, P2d> wolrdItems = new HashMap<Item, P2d>();
    private final List<Enemy> enemies = new ArrayList<Enemy>();
    private final List<BulletEntity> bullets = new ArrayList<BulletEntity>();
    private final List<GameEntity> obstacles = new ArrayList<GameEntity>();
    private Optional<MilkEntity> player = Optional.empty();
    private Optional<P2d> playerPosition = Optional.empty();

    /**
     * Public constructor.
     * 
     * @param area dimension of game world area
     */
    public AbstractWorld(final Rectangle area) {
        this.worldArea = area;
    }

    @Override
    public Rectangle getWorldArea() {
        return this.worldArea;
    }

    @Override
    public void insertItem(Item obj, P2d pos) {
        this.wolrdItems.put(obj, pos);
    }

    @Override
    public void removeItem(Item obj) {
        if (this.wolrdItems.containsKey(obj)) {
            this.wolrdItems.remove(obj);
            setChanged();
            notifyObservers(WorldEvents.ITEMPICK);
        }
    }

    @Override
    public void insertEnemy(Enemy enemy) {
        if (this.checkInBounds(enemy)) {
            this.enemies.add(enemy);
        }
    }

    @Override
    public void removeEnemy(Enemy enemy) {
        if (this.enemies.contains(enemy)) {
            this.enemies.remove(enemy);
            setChanged();
            notifyObservers(WorldEvents.ENEMY_KILLED);
            notifyObservers(Integer.valueOf(enemy.getScore()));
        }
    }

    @Override
    public void insertBullet(BulletEntity bullet) {
        if (checkInBounds(bullet)) {
            this.bullets.add(bullet);
        }
        setChanged();
        notifyObservers(WorldEvents.SHOOT);
    }

    @Override
    public void removeBullet(BulletEntity bullet) {
        if (this.bullets.contains(bullet)) {
            this.bullets.remove(bullet);
        }
    }

    @Override
    public void insertObstacle(GameEntity obstacle) {
        if (this.checkInBounds(obstacle)) {
            this.obstacles.add(obstacle);
        }
    }

    @Override
    public void removeObstacle(GameEntity obstacle) {
        if (this.obstacles.contains(obstacle)) {
            this.obstacles.remove(obstacle);
            setChanged();
            notifyObservers(WorldEvents.OBSTACLE_DESTROYED);
        }
    }

    @Override
    public void insertPlayer(MilkEntity player) {
        if (this.checkInBounds(player)) {
            this.player = Optional.ofNullable(player);
            this.playerPosition = Optional.ofNullable(player.getCurrentPos());
        }
    }

    @Override
    public void killPlayer(MilkEntity player) {
        this.player = Optional.empty();
        setChanged();
        notifyObservers(WorldEvents.PLAYER_DEATH);
    }

    @Override
    public Optional<P2d> getEnemyPosition(Enemy enemy) {
        if (this.enemies.contains(enemy)) {
            return Optional.of(enemy.getCurrentPos());
        }
        return Optional.empty();
    }

    @Override
    public Optional<P2d> getItemPosition(Item item) {
        if (this.wolrdItems.containsKey(item)) {
            return Optional.of(wolrdItems.get(item));
        }
        return Optional.empty();
    }

    @Override
    public Optional<P2d> getPlayerPosition() {
        return this.playerPosition;
    }

    @Override
    public List<Item> getItems() {
        List<Item> out = new ArrayList<Item>(this.wolrdItems.keySet());
        return Collections.unmodifiableList(out);
    }

    @Override
    public List<Enemy> getEnemies() {
        return Collections.unmodifiableList(this.enemies);
    }

    @Override
    public Optional<MilkEntity> getPlayer() {
        return this.player;
    }

    @Override
    public List<GameEntity> getObstacles() {
        return Collections.unmodifiableList(this.obstacles);
    }

    @Override
    public void populateWorld(List<EntityController> entities, Map<Item, P2d> equipments) {
        entities.forEach((c) -> {

            equipments.forEach((e, p) -> {
                this.wolrdItems.put(e, p);
            });

            if (c.getEntity() instanceof Enemy) {
                this.insertEnemy((Enemy) c.getEntity());
            }

            if (c.getEntity() instanceof MilkEntity) {
                this.insertPlayer((MilkEntity) c.getEntity());
            }

        });
    }
}
