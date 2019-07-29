package theMilkWay;

import javafx.application.Application;
import javafx.geometry.Dimension2D;
import javafx.stage.Stage;
import tmw.controller.GameStateSelectorImpl;
import tmw.controller.MainController;
import tmw.controller.MainControllerImpl;
import tmw.controller.MenuControllerImpl;
import tmw.test.camera.TestViewCamera;
import tmw.controller.StageController;
import tmw.controller.StageControllerImpl;
import tmw.view.MainViewImpl;

public class TheMilkWay extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {

		
//		final MainViewImpl view = new MainViewImpl(primaryStage, new Dimension2D(800, 600));
//		final GameStateSelectorImpl stateSelector = new GameStateSelectorImpl(view);
//		StageController stageController = new StageControllerImpl(primaryStage);
//		final MainController controller = new MainControllerImpl(view, stateSelector);
//		final MenuControllerImpl menu = new MenuControllerImpl(stageController, controller);
//		menu.start();

		
//		///NICOTEST CAMERA///
		final TestViewCamera view = new TestViewCamera(primaryStage, new Dimension2D(800, 600));

	}

}
