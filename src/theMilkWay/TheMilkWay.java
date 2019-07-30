package theMilkWay;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Dimension2D;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.geometry.Point2D;
import javafx.stage.Stage;
import tmw.common.V2d;
import tmw.controller.GameController;
import tmw.controller.GameControllerImpl;
import tmw.controller.MainControllerImpl;
import tmw.model.entities.BulletEntity;
import tmw.model.entities.BulletEntityImpl;
import tmw.test.camera.TestViewCamera;
import tmw.view.MainViewImpl;

public class TheMilkWay extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {

		
		utilities.ImageUtility.getAbbraccioImages().stream().forEach(x -> System.out.println(x.toString()));
		
		
		/*
		//devAle 
		final MainViewImpl view = new MainViewImpl(primaryStage, new Dimension2D(800, 600));
		new MainControllerImpl(view).init();
		*/
		
		/*devSimone
		BorderPane m = new BorderPane();
		GridPane gr = (GridPane)FXMLLoader.load(getClass().getResource("/view/CreditView.fxml"));
		StackPane root = new StackPane();
		//m.setBackground(new Background(new BackgroundImage(i,BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,BackgroundPosition.CENTER,bs )));
		//root.getChildren().add(m);
		//root.getChildren().add(gr);
		Scene scene = new Scene(gr);
		primaryStage.setScene(scene);
		primaryStage.setMinHeight(450);
		primaryStage.setMinWidth(450);
		primaryStage.show();
		*/

		
		/*devNicola
		final TestViewCamera view = new TestViewCamera(primaryStage, new Dimension2D(800, 600));
		*/
	}

}
