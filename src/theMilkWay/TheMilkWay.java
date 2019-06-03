package theMilkWay;

import javafx.application.Application;
import javafx.stage.Stage;
import tmw.controller.MainControllerImpl;
import tmw.view.MainViewImpl;

public class TheMilkWay extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		// TODO Auto-generated method stub

		final MainControllerImpl controller = new MainControllerImpl();
		final MainViewImpl view = new MainViewImpl(primaryStage);
		controller.startGame(view);
	}

}
