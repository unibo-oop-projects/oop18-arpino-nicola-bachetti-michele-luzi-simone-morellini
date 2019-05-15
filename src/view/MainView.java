package view;

import javafx.stage.Stage;

public interface MainView extends Runnable{
	
	void display(Stage anyStage);
	
	void render();
}
