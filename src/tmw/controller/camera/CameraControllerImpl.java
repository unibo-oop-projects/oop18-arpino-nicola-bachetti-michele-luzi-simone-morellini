package tmw.controller.camera;

import java.util.Optional;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.Camera;
import javafx.scene.Parent;

/**
 * Simple controller for a camera. Camera is intended to be
 * the javaFx Camera. This controller can match camera to a
 * gameObject/entity in the gameWorld.
 * 
 * @author Nicola Arpino
 * @version 1.2
 *
 */
public class CameraControllerImpl implements CameraController {
	
	private final Camera camera;
	private final Optional<Parent> hud;
	private double posX;
	private double posY;
	private Dimension2D spriteOffset = new Dimension2D(16, 16);
	private Dimension2D resolution;
	
	
	/**
	 * Public constructor
	 * 
	 * @param camera camera to control
	 * @param hud parent which represents an hud
	 */
	public CameraControllerImpl(final Camera camera, final Parent hud, final Dimension2D res) {
		this.camera = camera;
		this.hud = Optional.ofNullable(hud);
		this.resolution = res;
		this.posX = 0;
		this.posY = 0;
	}
	
	@Override
	public void followEntiy(final Point2D pos) {
		this.camera.setTranslateX(pos.getX() - resolution.getWidth() / 2 + spriteOffset.getWidth());
		this.camera.setTranslateY(pos.getY() - resolution.getHeight() / 2 + spriteOffset.getHeight());

		this.posX = pos.getX();
		this.posY = pos.getY();

		this.moveHud();
	}
	
	@Override
	public void moveHud() {
		if(this.hud.isPresent()) {
			this.hud.get().setTranslateX(this.getCamPosition().getX() - resolution.getWidth() / 2 + spriteOffset.getWidth());
			this.hud.get().setTranslateY(this.getCamPosition().getY() - resolution.getHeight() / 2 + spriteOffset.getHeight());
		}
	}
	
	@Override
	public void zoomOnPlayer(final double scaleFactor) {
		
		if(this.hud.isPresent()) {
			
			this.hud.get().setScaleX(scaleFactor);
	    	this.hud.get().setScaleY(scaleFactor);
		}
		
    	this.camera.setScaleX(scaleFactor);
    	this.camera.setScaleY(scaleFactor);
    	
    	
    	this.hud.get().setLayoutX(((1 - scaleFactor) * 0.5 * resolution.getWidth()));
		this.hud.get().setLayoutY(((1 - scaleFactor) * 0.5 * resolution.getHeight()));
		this.camera.setLayoutX(((1 - scaleFactor) * 0.5 * resolution.getWidth()));
        this.camera.setLayoutY(((1 - scaleFactor) * 0.5 * resolution.getHeight()));
	}
	
	@Override
	public Point2D getCamPosition() {
		return new Point2D(this.posX, this.posY);
	}

	@Override
	public void setResolution(Dimension2D res) {
		this.resolution = res;
	}

}
