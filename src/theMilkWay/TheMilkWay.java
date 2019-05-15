package theMilkWay;

import controller.MainControllerImpl;
import core.GameModelImpl;
import javafx.application.Application;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;
import view.MainView;
import view.MainViewImpl;

public class TheMilkWay extends Application {
	
	
	public static void main ( String [] args ) {
		launch ( args ) ;
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		// TODO Auto-generated method stub
		
		
		final MainControllerImpl controller = new MainControllerImpl();
		final MainViewImpl view = new MainViewImpl(primaryStage);
		controller.startGame(view);
	}	

}
