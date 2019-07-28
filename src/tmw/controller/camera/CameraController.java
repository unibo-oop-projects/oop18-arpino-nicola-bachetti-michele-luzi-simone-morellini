package tmw.controller.camera;

import java.util.Optional;

import javafx.geometry.Point2D;
import javafx.scene.Camera;
import javafx.scene.layout.Pane;

/**
 * Simple controller for a camera. Camera is intended to be
 * the javaFx Camera. This controller can match camera to a
 * gameObject/entity in the gameWorld.
 * 
 * @author Nicola Arpino
 * @version 1.1
 *
 */
public class CameraController {
	
	private final Camera camera;
	private final Optional<Pane> hud;
	private double posX;
	private double posY;
	
	/**
	 * Public constructor
	 * 
	 * @param camera camera to control
	 * @param hud pane which represents an hud
	 */
	public CameraController(final Camera camera, final Pane hud) {
		this.camera = camera;
		this.hud = Optional.ofNullable(hud);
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
	 * This method allows to move hud.
	 * Should be used in addiction to followEntity to
	 * move both camera and hud
	 */
	public void moveHud() {
		if(this.hud.isPresent()) {
			this.hud.get().setTranslateX(this.getCamPosition().getX());
			this.hud.get().setTranslateY(this.getCamPosition().getY());
		}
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
