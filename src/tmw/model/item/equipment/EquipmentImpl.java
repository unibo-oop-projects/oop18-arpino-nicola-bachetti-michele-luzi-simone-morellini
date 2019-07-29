package tmw.model.item.equipment;

import tmw.model.item.AbstractItem;
import tmw.model.item.TemporaryItem;

/**
 * Implementation of {@link tmw.model.item.equipment.Equipment}
 * 
 * @author luzzo
 */
public class EquipmentImpl extends AbstractItem implements TemporaryItem{
	
	//private final ModelCharacter character;
	private final EquipmentType type;

	//TODO param
	public EquipmentImpl(EquipmentType type /*,ModelCharacter character*/) {
		super(type.getName(), type.getDescription(), type.getPoints());
		this.type=type;
		//this.character=character;
		
		// TODO Auto-generated constructor stub
	}

	@Override
	public void run() {
		
		//character.setDamage((int) (character.getDamage()+character.getDamage()*type.getMultiplier()));
		
		// TODO Auto-generated method stub
		
	}

	@Override
	public void stop() {
		
		//character.setDamage(character.DEFAULT_DAMAGE);
		
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getDuration() {
		return type.getDuration();
	}

}
