package tmw.model.item.powerup;

import tmw.model.entities.MilkEntity;

/**
 * Class to implements the effect of the sugar cane item that increases the
 * speed of the character of a percentage for a specific period of time.
 * <p>
 * Extension of the abstract class
 * {@link tmw.model.item.powerup.AbstractPowerUp}
 */
public class SugarCanePowerUp extends AbstractPowerUp {

    /**
     * @param milk The model of the milk character
     */
    public SugarCanePowerUp(final MilkEntity milk) {
        super(PowerUpType.SUGAR_CANE, milk);
    }

    /**
     * increases character's speed of 50% for 30 seconds.
     */
    @Override
    public void activeEffect() {
        // this.getMilk().setSpeed((int) Math.round(this.getMilk().getDefaultSpeed() * PowerUpType.SUGAR_CANE.getMultiplier()));
    }

    /**
     * sets character's speed to the default.
     */
    @Override
    public void cancelEffect() {
        // this.milk.setDefaultSpeed();
    }
}
