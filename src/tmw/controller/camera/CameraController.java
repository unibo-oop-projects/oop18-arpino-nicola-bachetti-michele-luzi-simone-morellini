package tmw.controller.camera;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;

public interface CameraController {

	/**
	 * This method should be called each time
	 * the position of a entity changes. In this
	 * case moves automatically also an hud 
	 * if present.
	 * 
	 * @param pos pos to reach
	 */
	void followEntiy(final Point2D pos);
	
	/**
	 * This method allows to move hud.
	 * Should be used in addiction to followEntity to
	 * move both camera and hud
	 */
	void moveHud();
	
	/**
	 * Allows to modify resolution.
	 * 
	 * @param res
	 */
	void setResolution(Dimension2D res);
	
	/**
	 * Allows to zoom on the player position.
	 * 
	 * @param scaleFactor zoom value
	 */
	void zoomOnPlayer(final double scaleFactor);
	
	/**
	 * Getter for camera position
	 * 
	 * @return position
	 */
	Point2D getCamPosition();
}
