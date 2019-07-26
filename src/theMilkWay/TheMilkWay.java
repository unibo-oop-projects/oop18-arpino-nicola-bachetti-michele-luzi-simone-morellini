package theMilkWay;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Dimension2D;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import tmw.common.GameStatesList;
import tmw.controller.GameControllerImpl;
import tmw.controller.GameStateSelector;
import tmw.controller.GameStateSelectorImpl;
import tmw.controller.MainController;
import tmw.controller.MainControllerImpl;
import tmw.controller.MenuController;
import tmw.controller.MenuControllerImpl;
import tmw.test.camera.TestViewCamera;
import tmw.view.MainViewImpl;

public class TheMilkWay extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {

		
//		final MainViewImpl view = new MainViewImpl(primaryStage, new Dimension2D(800, 600));
//		final GameStateSelectorImpl stateSelector = new GameStateSelectorImpl(view);
//		final MainController controller = new MainControllerImpl(view, stateSelector);
//		final MenuControllerImpl menu = new MenuControllerImpl(stateSelector, controller);

		
		///NICOTEST CAMERA///
		final TestViewCamera view = new TestViewCamera(primaryStage, new Dimension2D(800, 600));

	}

}
