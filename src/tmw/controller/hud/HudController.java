package tmw.controller.hud;

import javafx.scene.Parent;

/**
 * Interface that handle the HUD
 * @author Alessandra
 *
 */
public interface HudController {

	/**
	 * Display all statistics on screen.
	 */
	void draw();
	
	/**
	 * Getter for the Hud .
	 * @return Hud
	 */
	Parent getHud();
	
	void setValue();
	
}
