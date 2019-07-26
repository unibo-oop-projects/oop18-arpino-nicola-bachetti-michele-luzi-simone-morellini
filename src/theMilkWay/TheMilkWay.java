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
import tmw.controller.StageController;
import tmw.controller.StageControllerImpl;
import tmw.view.MainViewImpl;

public class TheMilkWay extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {

		
		final MainViewImpl view = new MainViewImpl(primaryStage, new Dimension2D(800, 600));
		final StageController stageController = new StageControllerImpl(primaryStage);
		final GameStateSelectorImpl stateSelector = new GameStateSelectorImpl(view);
		final MainController controller = new MainControllerImpl(view, stateSelector);
		final MenuControllerImpl menu = new MenuControllerImpl(stageController, controller);
		menu.start();

//		BorderPane root = (BorderPane)FXMLLoader.load(getClass().getResource("/view/MenuView.fxml"));
//		Scene scene = new Scene(root);
//		primaryStage.setScene(scene);
//		primaryStage.setMinHeight(450);
//		primaryStage.setMinWidth(450);
	}

}
