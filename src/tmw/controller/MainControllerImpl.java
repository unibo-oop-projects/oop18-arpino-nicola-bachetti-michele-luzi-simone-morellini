package tmw.controller;

import javafx.animation.AnimationTimer;
import tmw.model.GameModel;
import tmw.model.GameModelImpl;
import tmw.model.audio.AudioMasterImpl;
import tmw.model.audio.AudioSfx;
import tmw.view.MainView;

public class MainControllerImpl implements MainController {

	private MainView view;
	private Long lastNanoTime = new Long(System.nanoTime());
	private GameModel model = new GameModelImpl();

	@Override
	public void startGame(MainView view) {
		this.view = view;
		
		Thread audio = new Thread(new AudioMasterImpl());
		audio.start();
		
		new AnimationTimer() {
			public void handle(long currentNanoTime) {

				// calculate time since last update.
				double elapsedTime = (currentNanoTime - lastNanoTime) / 1000000000.0;
				// input();
				// model.update(elapsedTime);
				view.render();
				
				lastNanoTime = currentNanoTime;
				
				System.out.println(elapsedTime);
			}
		}.start();
	}

}
