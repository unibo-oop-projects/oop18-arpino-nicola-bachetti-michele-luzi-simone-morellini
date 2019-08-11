package tmw.model.entities;

import java.util.Optional;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

public class StelleEntityImpl extends AbstractGameEntity implements Enemy {

    private static final int DEFAULT_HP_STELLE = 40;
    private static final int TIME_TO_SHOOT = 150;
    private static final double DIMENSION_PROPORTION_STELLE = 0.04;
    private static final int SCORE = 100;
    private static final double STANDARD_SPEED_STELLE = 0;
    private static final int CONTACT_DAMAGE = 20;

    private int timeToShoot = TIME_TO_SHOOT;

    public StelleEntityImpl(P2d pos, V2d vel, Dimension2D fieldSize) {
        super(GameEntityType.STELLA, pos, vel, DEFAULT_HP_STELLE, STANDARD_SPEED_STELLE,
                new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTION_STELLE,
                        fieldSize.getWidth() * DIMENSION_PROPORTION_STELLE));
    }

    @Override
    public void update(Optional<P2d> newPosition) {
        if (newPosition.isPresent()) {
            this.setPos(newPosition.get());
        }
        this.timeToShoot--;
    }

    @Override
    public void shoot() {
        this.timeToShoot = TIME_TO_SHOOT;
    }

    @Override
    public boolean readyToShoot() {
        return this.timeToShoot < 0;
    }

    @Override
    public int getScore() {
        return SCORE;
    }

    @Override
    public void setDimension(final Dimension2D dimension) {
        this.dimension = new Dimension2D(DIMENSION_PROPORTION_STELLE * dimension.getWidth(),
                DIMENSION_PROPORTION_STELLE * dimension.getWidth());
    }

    @Override
    public int getContatcDamage() {
        return CONTACT_DAMAGE;
    }

}
