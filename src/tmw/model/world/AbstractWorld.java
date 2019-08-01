package tmw.model.world;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javafx.beans.Observable;
import javafx.geometry.Point2D;
import javafx.scene.shape.Rectangle;
import tmw.controller.entities.EntityController;
import tmw.model.GameEntity;
import tmw.model.entities.BulletEntity;
import tmw.model.entities.Enemy;
import tmw.model.entities.MilkEntity;
import tmw.model.item.Item;

/**
 * Game world abstract class which implements GameWorld interface.
 * Should be extended by each gameLevel.
 * 
 * @author Nicola Arpino
 * @version 1.2
 */
public abstract class AbstractWorld implements GameWorld, Observable {

	private final Rectangle worldArea;
	private final Map<Item, Point2D> wolrdItems = new HashMap<Item, Point2D>();
	private final List<GameEntity> enemies = new ArrayList<GameEntity>();
	private final List<GameEntity> playerBullets = new ArrayList<GameEntity>();
	private final List<GameEntity> enemiesBullets = new ArrayList<GameEntity>();
	private final List<GameEntity> obstacles = new ArrayList<GameEntity>();
	private Optional<GameEntity> player = Optional.empty();
	private Optional<Point2D> playerPosition = Optional.empty();

	public AbstractWorld(final Rectangle area) {
		this.worldArea = area;
	}

	@Override
	public Rectangle getWorldArea() {
		return this.worldArea;
	}

	@Override
	public void insertItem(Item obj, Point2D pos) {
		this.wolrdItems.put(obj, pos);
	}

	@Override
	public void removeItem(Item obj) {
		if(this.wolrdItems.containsKey(obj)) {
			this.wolrdItems.remove(obj);
		}
	}

	@Override
	public void insertEnemy(GameEntity enemy) {
		if(this.checkInBounds(enemy)){
			this.enemies.add(enemy);
		}
	}

	@Override
	public void removeEnemy(GameEntity enemy) {
		if(this.enemies.contains(enemy)) {
			this.enemies.remove(enemy);
		}
	}

	@Override
		public void insertPlayerBullet(GameEntity playerBullet) {
		if(checkInBounds(playerBullet))
			this.playerBullets.add(playerBullet);
		}

	@Override
		public void removePlayerBullet(GameEntity playerBullet) {
			if(this.playerBullets.contains(playerBullet)) {
				this.playerBullets.remove(playerBullet);
			}
		}
	
	@Override
	public void insertEnemyBullet(GameEntity enemyBullet) {
		if(this.checkInBounds(enemyBullet)) {
			this.enemiesBullets.add(enemyBullet);
		}
	}
	
	@Override
	public void removeEnemyBullet(GameEntity enemyBullet) {
		if(this.enemiesBullets.contains(enemyBullet)) {
			this.enemiesBullets.remove(enemyBullet);
		}
	}
	
	@Override
		public void insertObstacle(GameEntity obstacle) {
		if(this.checkInBounds(obstacle)) {
			this.obstacles.add(obstacle);		
		}
		}
	
	@Override
		public void removeObstacle(GameEntity obstacle) {
			if(this.obstacles.contains(obstacle)) {
				this.obstacles.remove(obstacle);
			}
		}

	@Override
	public void insertPlayer(GameEntity player) {
		if(this.checkInBounds(player)) {
			this.player = Optional.ofNullable(player);
			this.playerPosition = Optional.ofNullable(player.getCurrentPos());
		}
	}

	@Override
	public void killPlayer(GameEntity player) {
		this.player = Optional.empty();
	}

	@Override
	public Optional<Point2D> getEnemyPosition(GameEntity enemy) {
		if(this.enemies.contains(enemy)) {
			return Optional.of(enemy.getCurrentPos());
		}
		return Optional.empty();
	}

	@Override
	public Optional<Point2D> getItemPosition(Item item) {
		if(this.wolrdItems.containsKey(item)) {
			return Optional.of(wolrdItems.get(item));
		}
		return Optional.empty();
	}

	@Override
	public Optional<Point2D> getPlayerPosition() {
		return this.playerPosition;
	}

	@Override
	public List<Item> getItems() {
		List<Item> out = new ArrayList<Item>(this.wolrdItems.keySet());
		return Collections.unmodifiableList(out);
	}

	@Override
	public List<GameEntity> getEnemies() {
		return Collections.unmodifiableList(this.enemies);
	}

	@Override
	public Optional<GameEntity> getPlayer() {
		return this.player;
	}
	
	@Override
	public List<GameEntity> getObstacles() {
		return Collections.unmodifiableList(this.obstacles);
	}

	@Override
		public void populateWorld(List<EntityController> entities) {
		entities.forEach((c)->{
			
			if(c.getEntity() instanceof Enemy) {
				this.insertEnemy(c.getEntity());
			}
			
			if(c.getEntity() instanceof MilkEntity) {
				this.insertPlayer(c.getEntity());
			}
			
			//What about bullets?
		});
		}
}
