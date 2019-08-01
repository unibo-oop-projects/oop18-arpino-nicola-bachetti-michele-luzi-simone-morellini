package tmw.model.item.powerup;

import tmw.model.entities.MilkEntity;

/**
 * Class to implements the effect of the sugar cane item that increases the speed of the
 * character of a percentage for a specific period of time.
 * <p>
 * Extension of the abstract class {@link tmw.model.item.powerup.AbstractPowerUp}
 * 
 * @author luzzo
 */
public class SugarCanePowerUp extends AbstractPowerUp{

	public SugarCanePowerUp(MilkEntity milk) {
		super(PowerUpType.SUGAR_CANE, milk);
	}

	@Override
	public void run() {
		this.milk.setVel(this.milk.getCurrentVel().mul(type.getMultiplier()));
	}

	@Override
	public void stop() {
		//this.milk.setDefaultVel();
	}

}
