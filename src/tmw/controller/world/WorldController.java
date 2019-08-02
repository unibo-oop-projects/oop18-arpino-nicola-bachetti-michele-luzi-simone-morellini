package tmw.controller.world;

import javafx.scene.Scene;
import tmw.model.world.GameWorld;

/**
 * This controller manages the world and it's view counterpart.
 * Allows to instantiate both of them and allows to react to 
 * world events by updating view.
 * 
 * @author Nicola Arpino
 * @version 1.1
 */
public interface WorldController {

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
	GameWorld getGameWorld();
	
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
	
}
