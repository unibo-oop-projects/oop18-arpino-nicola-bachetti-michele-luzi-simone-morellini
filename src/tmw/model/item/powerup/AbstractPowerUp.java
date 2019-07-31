package tmw.model.item.powerup;

import tmw.model.entities.MilkEntity;
import tmw.model.item.AbstractItem;
import tmw.model.item.TemporaryItem;

/**
 * Abstract class to implements the features and methods common to all types of power-up.
 * <p>
 * Implementation of {@link tmw.model.item.TemporaryItem}
 * <br>
 * Extension of {@link tmw.model.item.AbstractItem}
 * 
 * @author luzzo
 */
public abstract class AbstractPowerUp extends AbstractItem implements TemporaryItem{

	protected final PowerUpType type;
	
	/**
	 * @param type The type of the power-up where all his information is contained
	 * @param milk The model of the milk character
	 */
	public AbstractPowerUp(PowerUpType type, MilkEntity milk) {
		super(type.getName(), type.getDescription(), type.getPoints(), milk);
		this.type=type;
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
