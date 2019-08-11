package tmw.model;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;

/**
 * Class to represent an invisible element which has an height equal to the
 * height of the entire map.
 * <p>
 * Extension of {@link BaseGameObject}
 */
public abstract class Trigger extends BaseGameObject implements TriggerInterface {

    private static final double DIMENSION_PROPORTION_TRIGGER = 0.04;

    /**
     * @param x         The coordinate of the x axis where the trigger is positioned
     * @param fieldSize The dimension of the field
     */
    public Trigger(final int x, final Dimension2D fieldSize) {
        super(new P2d(x, 0),
                new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTION_TRIGGER, fieldSize.getHeight()));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setDimension(final Dimension2D dimension) {
        this.dimension = new Dimension2D(DIMENSION_PROPORTION_TRIGGER * dimension.getWidth(), dimension.getWidth());
    }

    /**
     * {@inheritDoc}
     */
    public abstract void activateTrigger();
}
