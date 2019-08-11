package tmw.model.entities;

import java.util.Optional;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

public class AbbraccioEntityImpl extends AbstractGameEntity implements Enemy {

    private final static int DEFAULT_HP_ABBRACCIO = 60;
    private final static double DIMENSION_PROPORTION_ABBRACCIO = 0.04;
    private final static double STANDARD_SPEED_ABBRACCIO = 2;
    private final static int SCORE = 200;
    private static final int CONTACT_DAMAGE = 30;

    public AbbraccioEntityImpl(P2d pos, V2d vel, Dimension2D fieldSize) {
        super(GameEntityType.ABBRACCIO, pos, vel, DEFAULT_HP_ABBRACCIO, STANDARD_SPEED_ABBRACCIO,
                new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTION_ABBRACCIO,
                        fieldSize.getWidth() * DIMENSION_PROPORTION_ABBRACCIO));
    }

    @Override
    public void update(Optional<P2d> newPosition) {
        if (newPosition.isPresent()) {
            this.setPos(newPosition.get());
        }
    }

    @Override
    public int getScore() {
        return SCORE;
    }

    @Override
    public void shoot() {
    }

    @Override
    public boolean readyToShoot() {
        return false;
    }

    @Override
    public void setDimension(Dimension2D dimension) {
        this.dimension = new Dimension2D(DIMENSION_PROPORTION_ABBRACCIO * dimension.getWidth(),
                DIMENSION_PROPORTION_ABBRACCIO * dimension.getWidth());
    }

    @Override
    public int getContatcDamage() {
        return CONTACT_DAMAGE;
    }
}
