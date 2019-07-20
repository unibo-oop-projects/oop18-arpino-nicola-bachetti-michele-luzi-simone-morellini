package tmw.model.inventory;

import java.util.LinkedList;
import java.util.List;

import tmw.model.item.Item;

/**
 * Implementation of {@link tmw.model.inventory.Inventory}
 * 
 * @author luzzo
 */
public class InventoryImpl implements Inventory {
	
	private final List<Item> items;
	private static final int MAX_SLOT = 5;
	
	
	public InventoryImpl() {
		this.items = new LinkedList<>();
	}
	
	@Override
	public boolean isFull() {
		return items.size()>MAX_SLOT;
	}
	
	@Override
	public void addItem(Item item) {
		items.add(item);
	}

	@Override
	public void removeItem(Item item) {
		items.remove(item);
	}

	@Override
	public List<Item> getAll() {
		return items;
	}

}
