package tmw.view;

import tmw.common.P2d;
import tmw.model.GameObject;

/**
 * This is the camera interface. It has to show
 * a restricted portion of a game-level/game world.
 * 
 * @author  Nicola Arpino
 * @version 1.0
 */

public interface Camera {
	
	/**
	 * Link camera with a GameObject in order to
	 * follow it
	 * 
	 * @param obj the link object
	 */
	public void matchToObject(GameObject obj);
	
	
	/**
	 * Allows to move camera 
	 * 
	 * @param pos position to move in
	 */
	public void move (P2d pos);
}
