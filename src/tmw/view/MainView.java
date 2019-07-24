package tmw.view;

import javafx.stage.Stage;

public interface MainView {
	

	void display(final Stage anyStage);
	
	void render();

	Stage getStage();
}
