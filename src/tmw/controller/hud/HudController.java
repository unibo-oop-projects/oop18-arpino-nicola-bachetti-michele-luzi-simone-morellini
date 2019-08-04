package tmw.controller.hud;

import java.util.List;

import javafx.scene.Parent;
import tmw.model.item.Item;
import tmw.view.hud.HudView;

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
	 * Set the current player's life.
	 * @param life player's life
	 */
	void setLife(final int life);
	
	/**
	 * Set the current score.
	 * @param score player's score
	 */
	void setScore(final int score);
	
	/**
	 * Set the items present in the inventory.
	 * @param items list of items
	 */
	void setItems(final List<Item> items);
	
	/**
	 * Getter for the Hud .
	 * @return Hud
	 */
	Parent getHud();
}
