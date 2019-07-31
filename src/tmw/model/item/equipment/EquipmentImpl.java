package tmw.model.item.equipment;

import tmw.model.entities.MilkEntity;
import tmw.model.item.AbstractItem;
import tmw.model.item.TemporaryItem;

/**
 * A type of item that, when used, increases the damage inflicted by the character of a percentage for a specific period of time.
 * <p>
 * Implementation of {@link tmw.model.item.TemporaryItem}
 * <br>
 * Extension of {@link tmw.model.item.AbstractItem}
 * 
 * @author luzzo
 */
public class EquipmentImpl extends AbstractItem implements TemporaryItem{
	
	private final EquipmentType type;

	/**
	 * @param type The type of the equipment where all his information is contained
	 * @param milk The model of the milk character
	 */
	public EquipmentImpl(EquipmentType type, MilkEntity milk) {
		super(type.getName(), type.getDescription(), type.getPoints(), milk);
		this.type=type;
	}

	@Override
	public void run() {
		this.milk.setDamage((int) (this.milk.getDefaultDamage()*type.getMultiplier()));
	}

	@Override
	public void stop() {
		this.milk.setDefaultDamage();
	}

	@Override
	public int getDuration() {
		return type.getDuration();
	}

	@Override
	public void useItem() {
		
		//new ControllerTime(this);
		
		// TODO Auto-generated method stub
		
	}

}
