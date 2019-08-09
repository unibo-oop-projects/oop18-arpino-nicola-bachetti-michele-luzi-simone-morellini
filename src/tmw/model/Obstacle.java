package tmw.model;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;

public class Obstacle extends BaseGameObject {

    private static final double DIMENSION_PROPORTION_OBSTACLE = 0.04;

    public Obstacle(final P2d pos, final Dimension2D fieldSize) {
        super(pos, new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTION_OBSTACLE,
                fieldSize.getWidth() * DIMENSION_PROPORTION_OBSTACLE));
    }

}
