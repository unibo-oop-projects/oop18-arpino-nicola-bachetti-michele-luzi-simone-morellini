package theMilkWay;

import javafx.application.Application;
import javafx.geometry.Dimension2D;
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
	
	private BulletEntity b = new BulletEntityImpl(new Point2D(0, 0), new V2d(0, 0), new Dimension2D(800, 600));

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		
		//devAle 
		final MainViewImpl view = new MainViewImpl(primaryStage, new Dimension2D(800, 600));
		new MainControllerImpl(view).init();


		
//		///NICOTEST CAMERA///
//		final TestViewCamera view = new TestViewCamera(primaryStage, new Dimension2D(800, 600));

	}

}
