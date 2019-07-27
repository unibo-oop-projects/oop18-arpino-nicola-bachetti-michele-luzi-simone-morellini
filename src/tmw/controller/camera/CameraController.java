package tmw.controller.camera;

import javafx.geometry.Point2D;

import javafx.scene.Camera;
import tmw.model.GameEntity;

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
	 * obj changes it's position. In this way 
	 * camera follows the obj
	 * 
	 * @param obj obj to follow
	 */
	public void followEntiy(final GameEntity obj) {
		final Point2D objPos = obj.getCurrentPos();
		this.camera.setTranslateX(objPos.getX());
		this.camera.setTranslateY(objPos.getY());
		this.posX = objPos.getX();
		this.posY = objPos.getY();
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
