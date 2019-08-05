package tmw.controller.game;

import javafx.animation.AnimationTimer;
import tmw.controller.world.WorldController;
import tmw.model.GameModel;
import tmw.model.GameModelImpl;
import tmw.view.level.GameLevelView;

public class GameControllerImpl implements GameController{

	private final GameLevelView view;
	private final GameModel model;
	private final WorldController worldController;
	private Long lastNanoTime;
	private AnimationTimer animationTimer;
	private boolean ended = false;
	private boolean isAlive = true;
	
	
	public GameControllerImpl(WorldController worldController) {
		this.worldController = worldController;
		this.view = this.worldController.getView();
		this.model = new GameModelImpl();
		this.lastNanoTime =  new Long(System.nanoTime());
		this.animationTimer = new AnimationTimer() {
			
			@Override
			public void handle(long currentNanoTime) {

				double elapsedTime = (currentNanoTime - lastNanoTime) / 1000000000.0;
				
				worldController.updateEntities(elapsedTime);
				
				worldController.renderEntites();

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
