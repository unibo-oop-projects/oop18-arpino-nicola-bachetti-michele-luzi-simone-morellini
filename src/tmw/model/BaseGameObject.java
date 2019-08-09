package tmw.model;

import javafx.geometry.Dimension2D;
import javafx.geometry.Rectangle2D;
import tmw.common.P2d;

public class BaseGameObject implements GameObject {

    private P2d pos;
    private final Dimension2D dimension;

    protected BaseGameObject(final P2d pos, final Dimension2D dimension) {
        this.pos = pos;
        this.dimension = dimension;
    }

    @Override
    public void setPos(final P2d position) {
        this.pos = new P2d(position.getX(), position.getY());
    }

    @Override
    public Rectangle2D getBoundary() {
        return new Rectangle2D(this.pos.getX(), this.pos.getY(), this.dimension.getWidth(), this.dimension.getHeight());
    }

    @Override
    public P2d getCurrentPos() {
        return pos;
    }

    @Override
    public P2d getCentralPosition() {
        final P2d upperLeftCorner = new P2d(this.getBoundary().getMinX(), this.getBoundary().getMinY());
        final P2d lowerRightCorner = new P2d(this.getBoundary().getMaxX(), this.getBoundary().getMaxY());
        return new P2d((upperLeftCorner.getX() + lowerRightCorner.getX()) / 2, (upperLeftCorner.getY() + lowerRightCorner.getY()) / 2);
    }

    @Override
    public Dimension2D getDimension() {
        return dimension;
    }

    @Override
    public boolean intersect(final GameObject object) {
        return this.getBoundary().intersects(object.getBoundary());
    }

}
