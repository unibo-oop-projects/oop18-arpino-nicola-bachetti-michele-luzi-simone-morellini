package controller;

import core.GameModel;
import core.GameModelImpl;
import javafx.animation.AnimationTimer;
import view.MainView;

public class MainControllerImpl implements MainController {

	private MainView view;
	private Long lastNanoTime = new Long(System.nanoTime());
	private GameModel model = new GameModelImpl();

	@Override
	public void startGame(MainView view) {
		this.view = view;
		new AnimationTimer() {
			public void handle(long currentNanoTime) {

				// calculate time since last update.
				double elapsedTime = (currentNanoTime - lastNanoTime) / 1000000000.0;
				// input();
				// model.update(elapsedTime);
				view.render();
				lastNanoTime = currentNanoTime;

			}
		}.start();

	}

}
