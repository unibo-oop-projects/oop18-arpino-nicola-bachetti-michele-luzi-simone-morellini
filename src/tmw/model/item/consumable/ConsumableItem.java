package tmw.model.item.consumable;

import tmw.model.item.Item;

/**
 * A type of item that, when used, restore a percentage of the character's life
 * 
 * @author luzzo
 */
public interface ConsumableItem extends Item {

	/**
	 * Method to increase character's life when he uses a consumable
	 */
	void setMultiplier();
}
