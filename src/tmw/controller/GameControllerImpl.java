package tmw.controller;

import javafx.animation.AnimationTimer;
import javafx.scene.Camera;
import javafx.scene.Group;
import javafx.scene.ParallelCamera;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import tmw.common.GameStatesList;
import tmw.controller.camera.CameraControllerImpl;
import tmw.model.GameModel;
import tmw.model.GameModelImpl;
import tmw.view.MainView;

public class GameControllerImpl implements GameController{

	private MainView view;
	private GameModel model;
	private MainController controller;
//	private final CameraControllerImpl cameraController;
	private final Camera camera = new ParallelCamera();
	private Long lastNanoTime;
	private AnimationTimer animationTimer;
	private boolean ended = false;
	private final StageController stage;
	private final GameStatesList level;
//	private final GameView GameView;
	
	

	public GameControllerImpl(MainController mainController, StageController stageController, GameStatesList level) {
		this.controller = mainController;
		this.level = level;
		this.stage = stageController;
		this.view = this.controller.getView();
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
//		stageController.getScene().setOnKeyPressed(e -> {
//			if(e.getCode().compareTo(KeyCode.SPACE) == 0) {
//				System.out.println("sto sparando");
//			}
//		});
//		stageController.setScene(gameView.getScene());
		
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
		controller.getView().getStage().setScene(new Scene(new Group(), 600, 400));
		controller.getView().getStage().getScene().setOnKeyPressed(e -> {
			if(e.getCode().compareTo(KeyCode.SPACE) == 0) {
				System.out.println("sto sparando");
			}
		});
	}	
	
}
