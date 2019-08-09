package tmw.model.world;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import javafx.geometry.Point2D;
import javafx.scene.shape.Rectangle;
import tmw.common.P2d;
import tmw.controller.entities.EntityController;
import tmw.model.*;
import tmw.model.entities.BulletEntity;
import tmw.model.entities.Enemy;
import tmw.model.entities.MilkEntity;
import tmw.model.item.AbstractTemporaryItem;
import tmw.model.item.Item;

/**
 * This class represents a gameWorld concept. World contains enemies, player,
 * items and bullets shoot by both enemies and player. All these entities are
 * closed in a gameWorldArea which represents the world size. 
 * There are multiple methods which allows to interact with game entities.
 * Note that this world is "static", it's intended to be a static container.
 * Allows also to be observed by an observer that'll be aware of changes.
 * 
 * @author  Nicola Arpino
 * @version 1.3
 */
public interface GameWorld {

    /**
     * This method check if entity it's placed in a valid position
     */
    default boolean checkInBounds(GameEntity entity) {
        if (this.getWorldArea().contains(new Point2D(entity.getCurrentPos().getX(), entity.getCurrentPos().getY()))) {
            return true;
        }
        return false;
    }

	/**
	 * Returns the worldArea.
	 * 
	 * @return area
	 */
	Rectangle getWorldArea();
	
	/**
	 * Insert item in world. Items have
	 * fixed position and must be specified
	 * because items does not have any position
	 * value inside their classes.
	 * 
	 * @param obj
	 * @param pos fixed position in world
	 */
	void insertItem(Item obj, P2d pos);
	
	/**
	 * Removes item in world.
	 * 
	 * @param obj
	 * @param pos fixed position
	 */
	void removeItem(Item obj);
	
	/**
	 * Insert enemy in world.
	 * 
	 * @param enemy generic enemy
	 */
	void insertEnemy(Enemy enemy);
	
	/**
	 * Removes enemy in world.
	 * 
	 * @param enemy generic enemy
	 */
	void removeEnemy(Enemy enemy);
	
	/**
	 * Insert a bullet in world.
	 * 
	 * @param bullet bullet entity
	 */
	void insertBullet(BulletEntity bullet);
	
	/**
	 * Removes bullet in world.
	 * 
	 * @param bullet bullet entity
	 */
	void removeBullet(BulletEntity bullet);
	
	/**
	 * Insert player in world.
	 * 
	 * @param player entity
	 */
	void insertPlayer(MilkEntity player);
	
	/**
	 * Removes the player. Represents player's death.
	 * 
	 * @param player player entity
	 */
	void killPlayer(MilkEntity player);
	
	/**
	 * Insert an obstacle (such as a simple wall)
	 * in the world.
	 * 
	 * @param obstacle obstacle entity to insert 
	 */
	void insertObstacle(GameEntity obstacle);
	
	/**
	 *	Removes an obstacle from the world. 
	 *
	 * @param obstacle
	 */
	void removeObstacle(GameEntity obstacle);
	
	/**
	 * Gets enemy position.
	 * 
	 * @param enemy 
	 * @return position of that enemy
	 */
	Optional<P2d> getEnemyPosition(Enemy enemy);
	
	/**
	 * Gets item position in world.
	 * 
	 * @param item
	 * @return item position
	 */
	Optional<P2d> getItemPosition(Item item);
	
	/**
	 * Gets player position in world.
	 * 
	 * @return player position
	 */
	Optional<P2d> getPlayerPosition();

	/**
	 * Getter for world items.
	 * 
	 * @return list of items
	 */
	List<Item> getItems();
	
	/**
	 * Getter for enemies in world.
	 * 
	 * @return list of enemies
	 */
	List<Enemy> getEnemies();
	
	/**
	 * Getter for all obstacles in world.
	 * 
	 * @return list of obstacles
	 */
	List<GameEntity> getObstacles();
	
	/**
	 * Getter for current player in world.
	 * 
	 * @return player
	 */
	Optional<MilkEntity> getPlayer();
	
	/**
	 * Allows to populate world with entities.
	 * 
	 * @param entities entities with their positions
	 */
	void populateWorld(List<EntityController> entities, Map<Item, P2d> equipments);
}
