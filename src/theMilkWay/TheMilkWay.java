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
import tmw.view.MainViewImpl;

public class TheMilkWay extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		// TODO Auto-generated method stub


//		final MainControllerImpl controller = new MainControllerImpl();
		
		final MainViewImpl view = new MainViewImpl(primaryStage, new Dimension2D(800, 600));
//		final GameControllerImpl controller = new GameControllerImpl(view);
//		controller.init();

		//anche BorderPane root = (BorderPane)FXMLLoader.load((new File("res/view/MenuView.fxml").toURI().toURL()));

//		BorderPane root = (BorderPane)FXMLLoader.load(getClass().getResource("/view/MenuView.fxml"));
//		Scene scene = new Scene(root);
//		primaryStage.setScene(scene);
		GameStateSelectorImpl stateSelector = new GameStateSelectorImpl(view);
		MainController controller = new MainControllerImpl(view, stateSelector);
		MenuControllerImpl menu = new MenuControllerImpl(stateSelector, controller);
		//primaryStage.show();

	}

}
