package tmw.view;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import tmw.common.EntityDirection;
import tmw.model.GameEntity;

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
	void render(Image objImage, Rectangle2D box);
	
	/**
	 * Renders an object in the view
	 *  
	 * @param the entity to be rendere
	 * @param the direction that the entity is following, used to understand which image use
	 * @param the boundary of the entity
	 */
	void render(GameEntity entity, EntityDirection direction, Rectangle2D boundary);
	
	
	/**
	 * Getter for stage
	 * 
	 * @return current stage
	 */
	Stage getStage();
	
	
	void exit();
}
