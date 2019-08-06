package tmw.model.inventory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import tmw.common.CharacterStates;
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
	
	private static final int ITEM1 = 0;
	private static final int ITEM2 = 1;
	private static final int ITEM3 = 2;
	private static final int ITEM4 = 3;
	private static final int ITEM5 = 4;
	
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
	public Optional<Item> getItem(CharacterStates index) {
		
		switch(index) {
		case ITEM1:
			return items.get(ITEM1);
		case ITEM2:
			return items.get(ITEM2);
		case ITEM3:
			return items.get(ITEM3);
		case ITEM4:
			return items.get(ITEM4);
		case ITEM5:
			return items.get(ITEM5);
		default:
			return Optional.empty();
		}
	}
	
	@Override
	public List<Optional<Item>> getAll() {
		return items;
	}

}
