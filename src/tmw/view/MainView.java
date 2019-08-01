package tmw.view;

import javafx.geometry.Rectangle2D;

import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 * Main view interface. The mainView allows to render 
 * gameEntities
 * 
 * @author Nico
 *
 */
public interface MainView {

	
	/**
	 * Renders an object in a box that has a dimension and a position
	 * 
	 * @param objImage image to render
	 * @param box box to render in
	 */
	void render(Image objImage, Rectangle box);
	
	
	/**
	 * Getter for stage
	 * 
	 * @return current stage
	 */
	Stage getStage();
	
	
	void exit();
}
