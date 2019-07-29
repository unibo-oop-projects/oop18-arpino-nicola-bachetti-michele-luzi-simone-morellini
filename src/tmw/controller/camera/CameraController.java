package tmw.controller.camera;

import java.util.Optional;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.Camera;
import javafx.scene.layout.Pane;
import tmw.model.world.GameWorld;

/**
 * Simple controller for a camera. Camera is intended to be
 * the javaFx Camera. This controller can match camera to a
 * gameObject/entity in the gameWorld.
 * 
 * @author Nicola Arpino
 * @version 1.2
 *
 */
public class CameraController {
	
	private final Camera camera;
	private final Optional<Pane> hud;
	private final GameWorld world;
	private double posX;
	private double posY;
	private Dimension2D spriteOffset = new Dimension2D(16, 16);
	private Dimension2D resolution;
	
	
	/**
	 * Public constructor
	 * 
	 * @param camera camera to control
	 * @param hud pane which represents an hud
	 */
	public CameraController(final Camera camera, final Pane hud, final Dimension2D res, final GameWorld world) {
		this.camera = camera;
		this.hud = Optional.ofNullable(hud);
		this.resolution = res;
		this.world = world;
		this.posX = 0;
		this.posY = 0;
	}
	
	/**
	 * This method should be called each time
	 * the position of a entity changes. In this
	 * case moves automatically also an hud 
	 * if present.
	 * 
	 * @param pos pos to reach
	 */
	public void followEntiy(final Point2D pos) {
		this.camera.setTranslateX(pos.getX() - resolution.getWidth() / 2 + spriteOffset.getWidth());
		this.camera.setTranslateY(pos.getY() - resolution.getHeight() / 2 + spriteOffset.getHeight());

		this.posX = pos.getX();
		this.posY = pos.getY();

		this.moveHud();
	}
	
	/**
	 * This method allows to move hud.
	 * Should be used in addiction to followEntity to
	 * move both camera and hud
	 */
	public void moveHud() {
		if(this.hud.isPresent()) {
			this.hud.get().setTranslateX(this.getCamPosition().getX() - resolution.getWidth() / 2 + spriteOffset.getWidth());
			this.hud.get().setTranslateY(this.getCamPosition().getY() - resolution.getHeight() / 2 + spriteOffset.getHeight());
		}
	}
	
	public void zoomOnPlayer(final double scaleFactor) {
		
		if(this.hud.isPresent()) {
			
			this.hud.get().setScaleX(scaleFactor);
	    	this.hud.get().setScaleY(scaleFactor);
		}
		
    	this.camera.setScaleX(scaleFactor);
    	this.camera.setScaleY(scaleFactor);
		this.camera.setLayoutX(((1 - scaleFactor) * 0.5 * resolution.getWidth()));
        this.camera.setLayoutY(((1 - scaleFactor) * 0.5 * resolution.getHeight()));
	}
	
	/**
	 * Check if camera reaches worldBounds. In that case
	 * camera should not move.
	 * 
	 * @param pos
	 */
	boolean stayInBounds(Point2D pos) {
		return true;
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
