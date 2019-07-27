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
	private final Thread audio;
	private AnimationTimer animationTimer = new AnimationTimer() {
		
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

	public GameControllerImpl(MainView view) {
		this.view = view;
		this.model = new GameModelImpl();
		this.audio = new Thread(new AudioMasterImpl());
		this.lastNanoTime =  new Long(System.nanoTime());
	}

	@Override
	public void init() {
		audio.start();
		
		
	}

	@Override
	public void stopGame() {
		animationTimer.stop();
		
	}

	@Override
	public void startGame() {
		animationTimer.start();
		
	}
	
	
}
