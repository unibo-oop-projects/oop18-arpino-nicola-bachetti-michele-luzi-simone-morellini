package tmw.model;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;

/**
 * Class to represent a trigger high like the whole room.
 */
public abstract class VerticalTrigger extends Trigger {

    /**
     * @param x         The coordinate of the x axis where the trigger is positioned
     * @param fieldSize The dimension of the field
     */
    public VerticalTrigger(final int x, final Dimension2D fieldSize) {
        super(new P2d(x,0), fieldSize);
    }

}
