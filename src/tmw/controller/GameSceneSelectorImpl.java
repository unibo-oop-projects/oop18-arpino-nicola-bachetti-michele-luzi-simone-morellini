package tmw.controller;

import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import tmw.common.GameStatesList;
import tmw.view.MainViewImpl;

public class GameSceneSelectorImpl implements GameSceneSelector{
	
	/**
	 * this class knows gameStates and allows to
	 * select the proper one by switching scene in
	 * the PrimaryStage of the application
	 * 
	 * @author  Nicola Arpino
	 * @version 1.0
	 */

	//by now simply changes with a "test" scene.
	
	private final MainViewImpl mainView;
	private Group newRoot = new Group();
	private Scene test = new Scene(newRoot);
	
	public GameSceneSelectorImpl(MainViewImpl view) {
		
		this.mainView = view;
		newRoot.getChildren().add(new Canvas(300,300));
	}
	
	@Override
	public void changeScene(GameStatesList state) {
		mainView.getStage().setScene(test);
	};
	
}
