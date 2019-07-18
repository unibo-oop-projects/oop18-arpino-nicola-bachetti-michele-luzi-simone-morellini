package tmw.controller;

import javafx.animation.AnimationTimer;
import tmw.core.AudioMasterImpl;
import tmw.core.GameModel;
import tmw.core.GameModelImpl;
import tmw.view.MainView;

public class MainControllerImpl implements MainController {

	private MainView view;
	private Long lastNanoTime = new Long(System.nanoTime());
	private GameModel model = new GameModelImpl();
	private int i = 0;

	@Override
	public void startGame(MainView view) {
		this.view = view;
		new AnimationTimer() {
			public void handle(long currentNanoTime) {

				i++;
				// calculate time since last update.
				double elapsedTime = (currentNanoTime - lastNanoTime) / 1000000000.0;
				// input();
				// model.update(elapsedTime);
				view.render();
				
				lastNanoTime = currentNanoTime;
				
				System.out.println(elapsedTime);
				
				if(i>100) {
					view.switchScene();
				}
			}
		}.start();
		
		new AudioMasterImpl();
	}

}
