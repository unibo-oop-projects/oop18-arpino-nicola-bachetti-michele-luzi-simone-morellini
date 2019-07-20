package tmw.model.inventory;

import java.util.List;

import tmw.model.item.Item;

/**
 * Interface to manage the items that the character carries
 * 
 * @author luzzo
 */
public interface Inventory {
	
	/**
     * @return whether the inventory is full.
     */
	boolean isFull();

	/**
     * This method add the passed item in the Inventory.
     * 
     * @param item the item to add.
     */
    void addItem(Item item);

    /**
     * This method remove the passed item from the Inventory.
     * 
     * @param item the item to remove.
     */
    void removeItem(Item item);

    /**
     * Returns a list of the inventory's items.
     * 
     * @return the List of items in the inventory.
     */
    List<Item> getAll();
}
