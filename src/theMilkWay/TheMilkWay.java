package theMilkWay;

import controller.mainControllerImpl;
import core.gameModelImpl;
import javafx.application.Application;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;
import wiew.mainView;
import wiew.mainViewImpl;

public class TheMilkWay extends Application {
	
	private gameModelImpl gameEngine = new gameModelImpl();
	
	public static void main ( String [] args ) {
		launch ( args ) ;
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		// TODO Auto-generated method stub
		
		
		final mainControllerImpl controller = new mainControllerImpl();
		final mainViewImpl view = new mainViewImpl(primaryStage);
		controller.startGame();
	}	

}
