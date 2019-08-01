package tmw.model.inventory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import tmw.model.item.Item;

/**
 * Class to manage the items that the character carries in the inventory and
 * to add new item collected in the game map
 * <p>
 * Implementation of {@link tmw.model.inventory.Inventory}
 * 
 * @author luzzo
 */
public class InventoryImpl implements Inventory {
	
	private final List<Optional<Item>> items;
	private static final int MAX_SLOT = 5;
	
	public InventoryImpl() {
		this.items = new ArrayList<>();
		for(int i=0; i<MAX_SLOT; i++) {
			items.add(Optional.empty());
		}
	}
	
	@Override
	public boolean isFull() {
		for(int i=0; i<MAX_SLOT; i++) {
			if(!items.get(i).isPresent()) {
				return false;
			}
		}
		return true;
	}
	
	@Override
	public void addItem(Item item) {
		for(int i=0; i<MAX_SLOT; i++) {
			if(!items.get(i).isPresent()) {
				items.set(i,Optional.of(item));
				return;
			}
		}
	}

	@Override
	public void removeItem(final int index) {
		items.set(index, Optional.empty());
	}

	@Override
	public Optional<Item> getItem(int index) {
		return items.get(index);
	}
	
	@Override
	public List<Optional<Item>> getAll() {
		return items;
	}

}
