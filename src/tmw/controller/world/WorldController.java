package tmw.controller.world;

import java.util.List;
import java.util.Observer;

import javafx.geometry.Dimension2D;
import javafx.scene.Scene;
import tmw.controller.entities.BulletController;
import tmw.controller.entities.EntityController;
import tmw.controller.entities.MilkController;
import tmw.controller.hud.HudController;
import tmw.view.level.AbstractLevelView;
import tmw.model.world.AbstractWorld;

/**
 * This controller manages the world and it's view counterpart. Allows to
 * instantiate both of them and allows to react to world events by updating
 * view.
 * 
 * @version 1.2
 */
public interface WorldController extends Observer {

	/**
	 * This method should be called to initialize 
	 * controllers.
	 */
	void init();
	
	/**
	 * Method to load a specific room.
	 * 
	 * @param room room to load
	 */
	void loadRoom(WorldDispenser room);
	
	/**
	 * Allows to create a player.
	 */
	void createPlayer();
	
	/**
	 * Getter for gameWorld.
	 * 
	 * @return current world
	 */
	AbstractWorld getGameWorld();
	
	/**
	 * Getter for level Scene.
	 * 
	 * @return level scene
	 */
	Scene getScene();
	
	/**
	 * Allows to update game entities.
	 * 
	 * @param dt time since last update
	 */
	void updateEntities(double dt);
	
	/**
	 * Allows to render entities.
	 */
	void renderEntites();
	
	/**
	 * This method should be called when game changes its resolution,
	 * because hitBox is in proportion with game resolution has to be
	 * recalculated.
	 * 
	 * @param dim {@link Dimension2D} new game resolution
	 */
	void updateEntitiesHitBox(Dimension2D dim);
	
	/**
	 * Getter for entities loaded.
	 * 
	 * @return list of entities
	 */
	List<EntityController> getEntitiesLoaded();
	
	/**
	 * This method can remove an entity in world by
	 * removing first his controller and then his
	 * GameEntity instance.
	 * 
	 * @param an entity to manage
	 */
	void removeEntityController (EntityController en);
	
	/**
	 * Insert a bulletController in world in 
	 * order to manage bullets.
	 * 
	 * @param blt bullet controller
	 */
	void addBullet(BulletController blt);
	
	/**
	 * Destroys a bullet in world by removing
	 * first his controller and then his model
	 * in world.
	 * 
	 * @param blt
	 */
	void removeBullet(BulletController blt);
	
	/**
	 * Getter for the level view
	 * @return level view
	 */
	AbstractLevelView getView();
	
	/**
	 * Increments score of specific value.
	 * 
	 * @param value value to add
	 */
	void incrementScore(int value);

	/**
	 * Getter for current score.
	 * 
	 * @return score
	 */
	int getActualScore();
	
	/**
	 * Getter for Hud controller
	 * @return Hud controller
	 */
	HudController getHud();
	
	/**
	 * Getter for the player controller
	 * @return the player controller
	 */
	MilkController getPlayer();


}
