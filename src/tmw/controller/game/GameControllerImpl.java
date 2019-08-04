package tmw.controller.game;

import javafx.animation.AnimationTimer;
import javafx.scene.Camera;
import javafx.scene.Group;
import javafx.scene.ParallelCamera;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import tmw.common.GameStatesList;
import tmw.controller.camera.CameraControllerImpl;
import tmw.controller.world.WorldController;
import tmw.model.GameModel;
import tmw.model.GameModelImpl;
import tmw.view.MainView;
import tmw.view.level.GameLevelView;

public class GameControllerImpl implements GameController{

	private GameLevelView view;
	private GameModel model;
	private WorldController worldController;
//	private final CameraControllerImpl cameraController;
	private final Camera camera = new ParallelCamera();
	private Long lastNanoTime;
	private AnimationTimer animationTimer;
	private boolean ended = false;
	private boolean isAlive = true;
//	private final GameView GameView;
	
	

	public GameControllerImpl(WorldController worldController) {
		this.worldController = worldController;
		this.view = this.worldController.getView();
		this.model = new GameModelImpl();
		this.lastNanoTime =  new Long(System.nanoTime());
		this.animationTimer = new AnimationTimer() {
			
			@Override
			public void handle(long currentNanoTime) {
				// calculate time since last update.
				double elapsedTime = (currentNanoTime - lastNanoTime) / 1000000000.0;
				// input();
				// model.update(elapsedTime);
				
				//SHOULD CALL THE APPROPIATE CONTROLLER.RENDER METHOD
				//view.render();
				lastNanoTime = currentNanoTime;
				
				System.out.println(elapsedTime);
				
				
			}
		};
		
	}


	@Override
	public void stop() {
		this.ended = true;
		animationTimer.stop();
//		new GameOverController().start();
//		view.exit();
		
		
		
	}

	@Override
	public void start() {
		animationTimer.start();
	}	
	
}
