package tmw.controller;

import javafx.scene.Scene;

public interface StageController {

	double getWidth();
	
	double getHeight();
	
	Scene getScene();
	
	void setScene(Scene scene);
}
