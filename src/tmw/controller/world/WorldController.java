package tmw.controller.world;

import javafx.scene.Scene;
import tmw.model.world.GameWorld;

/**
 * This controller manages the world and it's view counterpart.
 * Allows to instantiate both of them and allows to react to 
 * world events by updating view.
 * 
 * @author Nicola Arpino
 * @version 1.0
 */
public interface WorldController {

	/**
	 * This method should be called to initialize 
	 * controllers.
	 */
	void init();
	
	/**
	 * Allows to create a player to
	 * insert in world.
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
	
}
