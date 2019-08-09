package tmw.model.item.powerup;

import tmw.model.entities.MilkEntity;

/**
 * Class to implements the effect of the white sugar item that increases the
 * frequency of bullets of a percentage for a specific period of time.
 * <p>
 * Extension of the abstract class
 * {@link tmw.model.item.powerup.AbstractPowerUp}
 */
public class WhiteSugarPowerUp extends AbstractPowerUp {

    /**
     * @param milk The model of the milk character
     */
    public WhiteSugarPowerUp(final MilkEntity milk) {
        super(PowerUpType.WHITE_SUGAR, milk);
    }

    /**
     * increases the frequency of bullets of 50% for 30 seconds.
     */
    @Override
    public void activeEffect() {
        this.getMilk().setTimeForReload(
                (int) Math.round(this.getMilk().getDefaultTimeForReload() * PowerUpType.WHITE_SUGAR.getMultiplier()));
    }

    /**
     * sets the frequency of bullets to the default.
     */
    @Override
    public void cancelEffect() {
        this.getMilk().setDefaultTimeForReload();
    }
}
