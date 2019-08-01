package tmw.controller.world;

import java.util.Observable;
import java.util.Observer;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import tmw.common.V2d;
import tmw.controller.camera.CameraController;
import tmw.controller.camera.CameraControllerImpl;
import tmw.model.GameFactory;
import tmw.model.world.GameWorld;
import tmw.view.level.GameLevelView;

/**
 * This class implements {@link WorldController}.
 * 
 * @author Nicola Arpino
 * @version 1.0
 */
public class WorldControllerImpl implements Observer, WorldController{
	
	//quando muoiono le entità, eliminare controller
	//salvare la lista che è in room dando la possibilità di eliminare i controller
	//e contestualmente anche i nemici nel mondo
	//lista di bullet controller
	
	private GameWorld world;
	private GameLevelView levelView;
	private CameraController cameraController;
	private WorldInitializer initializer;
//	private PlayerController playerController;
	
	/**
	 * Public constructor
	 * 
	 * @param world world reference
	 * @param levelView world view reference
	 */
	public WorldControllerImpl(final GameWorld world, final GameLevelView levelView) {
		this.world = world;
		this.levelView = levelView;
	}
	
	@Override
	public void init() {
		
		//initialize level with entities
		this.initializer.execute(getGameWorld());
		this.cameraController = new CameraControllerImpl(levelView.getCamera(),levelView.getHud(), new Dimension2D(800, 600));
		//instantiate HUD controller
	}
	
	@Override
	public void update(Observable o, Object arg) {
		// TODO Auto-generated method stub
	}

	@Override
	public GameWorld getGameWorld() {
		return this.world;
	}

	@Override
	public Scene getScene() {
		return this.levelView.getLevelScene();
	}

	@Override
	public void createPlayer() {
		this.world.insertPlayer(GameFactory.getInstance().createMilk(new Point2D(0, 0), new V2d(0, 0), new Dimension2D(800, 600)));
	}

}
