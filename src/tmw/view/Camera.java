package tmw.view;

import tmw.common.P2d;
import tmw.core.GameObject;

/**
 * Simply camera interface.
 * 
 * @author  Nicola Arpino
 * @version 1.0
 */

public interface Camera {
	
	public void matchToObject(GameObject obj);
	
	public void move (P2d pos);
}
