package tmw.controller;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class StageControllerImpl implements StageController{
	
	private final Stage stage;
	
	public StageControllerImpl(Stage stage) {
		this.stage = stage;
	}

	@Override
	public double getWidth() {
		return this.stage.getMaxWidth();
	}

	@Override
	public double getHeight() {
		return this.stage.getHeight();
	}

	@Override
	public Scene getScene() {
		return this.stage.getScene();
	}

	@Override
	public void setScene(Scene scene) {
		this.stage.setScene(scene);
		this.stage.centerOnScreen();
		
	}

}
