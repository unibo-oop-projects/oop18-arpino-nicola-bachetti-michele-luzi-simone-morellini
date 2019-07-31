package tmw.model.item.powerup;

import tmw.model.entities.MilkEntity;

/**
 * Class to implements the effect of the white sugar item that increases the frequency of bullets
 * of a percentage for a specific period of time.
 * <p>
 * Extension of the abstract class {@link tmw.model.item.powerup.AbstractPowerUp}
 * 
 * @author luzzo
 */
public class WhiteSugarPowerUp extends AbstractPowerUp{

	public WhiteSugarPowerUp(MilkEntity milk) {
		super(PowerUpType.WHITE_SUGAR, milk);
	}

	@Override
	public void run() {
		this.milk.setTimeForReload((int) (this.milk.getDefaultTimeForReload()*type.getMultiplier()));
	}

	@Override
	public void stop() {
		this.milk.setDefaultTimeForReload();
	}
	
}
