package tmw.controller.camera;

import javafx.geometry.Point2D;
import javafx.scene.Camera;

/**
 * Simple controller for a camera. Camera is intended to be
 * the javaFx Camera. This controller can match camera to a
 * gameObject/entity in the gameWorld.
 * 
 * @author Nicola Arpino
 * @version 1.0
 *
 */
public class CameraController {
	
	
	private final Camera camera;
	private double posX;
	private double posY;
	
	public CameraController(final Camera camera) {
		this.camera = camera;
		this.posX = 0;
		this.posY = 0;
	}
	
	/**
	 * This method should be called each time
	 * the position of a entity changes.
	 * 
	 * @param pos pos to reach
	 */
	public void followEntiy(final Point2D pos) {
		this.camera.setTranslateX(pos.getX());
		this.camera.setTranslateY(pos.getY());
		this.posX = pos.getX();
		this.posY = pos.getY();
	}
	
	/**
	 * Getter for camera position
	 * 
	 * @return position
	 */
	public Point2D getCamPosition() {
		return new Point2D(this.posX, this.posY);
	}
}
