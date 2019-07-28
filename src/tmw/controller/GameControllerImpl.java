package tmw.controller;

import javafx.animation.AnimationTimer;
import tmw.model.GameModel;
import tmw.model.GameModelImpl;
import tmw.model.audio.AudioMasterImpl;
import tmw.view.MainView;

public class GameControllerImpl implements GameController{

	private MainView view;
	private GameModel model;
	private Long lastNanoTime;
	private AnimationTimer animationTimer;

	public GameControllerImpl(MainView view) {
		this.view = view;
		this.model = new GameModelImpl();
		this.lastNanoTime =  new Long(System.nanoTime());
		animationTimer = new AnimationTimer() {
			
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
	public void init() {
		
		
	}

	@Override
	public void stopGame() {
		animationTimer.stop();
		//view.exit();
		
		
		
	}

	@Override
	public void startGame() {
		init();
		animationTimer.start();
		
	}
	
	
}
