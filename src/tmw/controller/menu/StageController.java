package tmw.controller.menu;

import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Interface that handle the scene 
 * @author Alessandra
 *
 */
public interface StageController {

	/**
	 * @return the width of the scene 
	 */
	double getWidth();
	
	/**
	 * @return the height of the scene
	 */
	double getHeight();
	
	/**
	 * @return the current scene
	 */
	Scene getScene();
	
	/**
	 * set the scene received as a param
	 * @param scene
	 */
	void setScene(final Scene scene);
	
	Stage getStage();
	
	

	
	
}
