package tmw.view;

import javafx.geometry.Point2D;

import tmw.common.V2d;
import tmw.model.GameObject;

/**
 * This is the camera class. It has to show
 * a restricted portion of game-levels.
 * 
 * @author  Nicola Arpino
 * @version 1.0
 */

public class CameraImpl implements Camera {

	private static int WIDTH = 800;
	private static int HEIGHT = 600;
	
	private final int maxOffsetX = 0;
	private final int maxOffsetY = 0;
	
	private int actualWidth = 0;
	private int actualHeight = 0;
	

	private Point2D position = new Point2D(0, 0);

	private V2d velocity = new V2d(0, 0);
	
	public CameraImpl () {
		
	}
	
	public void matchToObject(GameObject obj) {
		this.velocity = obj.getCurrentVel();
		this.position = obj.getCurrentPos();
	}
	

	public void move (Point2D pos) {

		this.position = pos;
	}
	
	//getters-stetters
	
	public int getActualWidth() {
		return actualWidth;
	}

	public void setActualWidth(int actualWidth) {
		this.actualWidth = actualWidth;
	}

	public int getActualHeight() {
		return actualHeight;
	}

	public void setActualHeight(int actualHeight) {
		this.actualHeight = actualHeight;
	}
	
}
