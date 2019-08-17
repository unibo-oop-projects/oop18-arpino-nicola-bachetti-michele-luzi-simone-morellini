package tmw.model;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.model.entities.MilkEntity;

/**
 * This class represents the game door which, on contact with player,allows to
 * go to next room {@link WorldDispenser}.
 * 
 */
public class EscapeDoor extends BaseGameObject {

    private static final double PROPORTION_DOOR = 0.08;
    private boolean opend;

    public boolean isOpend() {
        return this.opend;
    }

    public void setOpend(boolean opend) {
        this.opend = opend;
    }

    /**
     * Public constructor for {@link EscapeDoor}.
     * 
     * @param pos       - the {@link P2d} which represents the position of the
     *                  object
     * @param dimension - the {@link Dimension2D} which represents the dimensions of
     *                  the object
     */
    public EscapeDoor(final P2d pos, final Dimension2D dimension) {
        super(pos, new Dimension2D(PROPORTION_DOOR * dimension.getWidth(), PROPORTION_DOOR * dimension.getWidth()));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setDimension(final Dimension2D dimension) {
        this.dimension = new Dimension2D(PROPORTION_DOOR * dimension.getWidth(),
                PROPORTION_DOOR * dimension.getWidth());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean intersect(final GameObject object) {
        if (object instanceof MilkEntity && this.getBoundary().intersects(object.getBoundary())) {
            this.setOpend(true);
            return true;
        }
        return false;
    }
}
