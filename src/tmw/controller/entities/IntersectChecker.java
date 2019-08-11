package tmw.controller.entities;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.model.BaseGameObject;

public class IntersectChecker extends BaseGameObject {

    protected IntersectChecker(P2d pos, Dimension2D dimension) {
        super(pos, dimension);
    }

    @Override
    public void setDimension(final Dimension2D dimension) {
        this.dimension = new Dimension2D(dimension.getWidth(), dimension.getHeight());
    }

}
