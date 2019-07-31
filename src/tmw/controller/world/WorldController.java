package tmw.controller.world;

import java.util.Observable;
import java.util.Observer;

import javafx.scene.Scene;
import tmw.controller.camera.CameraController;
import tmw.model.world.GameWorld;
import tmw.view.level.GameLevelView;

/**
 * This controller manages the world and it's view counterpart.
 * Allows to instantiate both of them and allows to react to 
 * world events by updating view.
 * 
 * @author Nicola Arpino
 * @version 1.0
 */
public class WorldController implements Observer{
	
	
	private GameWorld world;
	private GameLevelView levelView;
	
	public WorldController(final GameWorld world, final GameLevelView levelView) {
		this.world = world;
		this.levelView = levelView;
	}
	
	public GameWorld getGameWorld() {
		return this.world;
	}
	
	public Scene getScene() {
		return this.levelView.getLevelScene();
	}
	
	public CameraController getCameraController() {
		return this.levelView.getCameraContoller();
	}
	

	@Override
	public void update(Observable o, Object arg) {
		// TODO Auto-generated method stub
	}

}
