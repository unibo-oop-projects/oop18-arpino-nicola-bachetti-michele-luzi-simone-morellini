package tmw.controller.camera;

import tmw.common.P2d;

public interface CameraController {

	/**
	 * This method should be called each time
	 * the position of a entity changes. In this
	 * case moves automatically also an hud 
	 * if present.
	 * 
	 * @param pos pos to reach
	 */
	void followEntiy(final P2d pos);
	
	/**
	 * This method allows to move hud.
	 * Should be used in addiction to followEntity to
	 * move both camera and hud
	 */
	void moveHud();
	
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
	P2d getCamPosition();
}
