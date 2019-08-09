package tmw.model.item.powerup;

import tmw.model.item.AbstractTemporaryItem;

/**
 * Abstract class to implements the features and methods common to all types of
 * power-up.
 * <p>
 * Extension of {@link tmw.model.item.AbstractTemporaryItem}
 */
public abstract class AbstractPowerUp extends AbstractTemporaryItem {

    private final PowerUpType type;

    /**
     * @param type The type of the power-up where all his information is contained
     */
    public AbstractPowerUp(final PowerUpType type) {
        super(type.getName(), type.getDescription(), type.getPoints());
        this.type = type;
    }

    @Override
    public final int getDuration() {
        return type.getDuration();
    }
}
