package tmw.view;

import javafx.geometry.Rectangle2D;

import javafx.scene.image.Image;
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
	 * Can show-up the stage
	 * 
	 * @param anyStage
	 */
	void display(final Stage anyStage);
	
	/**
	 * Renders an object in a box that has a dimension and a position
	 * 
	 * @param objImage image to render
	 * @param box box to render in
	 */
	void render(Image objImage, Rectangle2D box);

	
	/**
	 * Getter for stage
	 * 
	 * @return current stage
	 */
	Stage getStage();
}
