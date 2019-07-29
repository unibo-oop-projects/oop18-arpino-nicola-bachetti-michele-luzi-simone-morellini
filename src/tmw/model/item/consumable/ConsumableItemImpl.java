package tmw.model.item.consumable;

import tmw.model.item.AbstractItem;

/**
 * Implementation of {@link tmw.model.item.consumable.ConsumableItem}
 * 
 * @author luzzo
 */
public class ConsumableItemImpl extends AbstractItem implements ConsumableItem {

	//private final ModelCharacter character;
	private final ConsumableItemType type;
	
	//TODO param
	public ConsumableItemImpl(ConsumableItemType type /*,ModelCharacter character*/) {
		super(type.getName(), type.getDescription(), type.getPoints());
		this.type=type;
		//this.character=character;
		
		// TODO Auto-generated constructor stub
	}

	@Override
	public void setMultiplier() {
		
		/*
		 * int increase = (int) charachter.getLife()+character.MAX_LIFE*type.getMultiplier();
		 * character.setLife(character.MAX_LIFE < increase ? character.MAX_LIFE : increase);
		 */
		
		// TODO Auto-generated method stub
		
	}

}
