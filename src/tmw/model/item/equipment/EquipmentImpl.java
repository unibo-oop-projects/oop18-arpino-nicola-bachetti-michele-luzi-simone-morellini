package tmw.model.item.equipment;

import tmw.model.entities.MilkEntity;
import tmw.model.item.AbstractTemporaryItem;

/**
 * A type of item that, when used, increases the damage inflicted by the character of a percentage for a specific period of time.
 * <p>
 * Extension of {@link tmw.model.item.AbstractTemporaryItem}
 * 
 * @author luzzo
 */
public class EquipmentImpl extends AbstractTemporaryItem{
	
	private final EquipmentType type;

	/**
	 * @param type	The type of the equipment where all his information is contained
	 * @param milk	The model of the milk character
	 */
	public EquipmentImpl(EquipmentType type, MilkEntity milk) {
		super(type.getName(), type.getDescription(), type.getPoints(), milk);
		this.type=type;
	}

	@Override
	public void activeEffect() {
		this.milk.setDamage((int) (this.milk.getDefaultDamage()*type.getMultiplier()));
	}

	@Override
	public void cancelEffect() {
		this.milk.setDefaultDamage();
	}

	@Override
	public int getDuration() {
		return type.getDuration();
	}
}
