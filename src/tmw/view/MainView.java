package tmw.view;

import javafx.geometry.Dimension2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 * Main view interface. The mainView allows to render 
 * gameEntities
 * 
 * @author Nicola Arpino
 * @version 1.2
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
	 * Getter for stage.
	 * 
	 * @return current stage
	 */
	Stage getStage();
	
	/**
	 * Getter for canvas.
	 * 
	 * @return current canvas
	 */
	Canvas getCanvas();
	
	/**
	 * Getter for gameResolution.
	 * 
	 * @return game-resolution
	 */
	Dimension2D getGameResolution();
	
	/**
	 * Closes the game.
	 */
	void exit();
}
