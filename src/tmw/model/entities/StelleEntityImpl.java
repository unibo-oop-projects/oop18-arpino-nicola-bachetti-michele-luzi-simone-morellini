package tmw.model.entities;

import java.util.Optional;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

/**
 * This Class represents the enemy Stelle; this particular entity doesn't move
 * and only thing he does is shooting against the main character.
 */
public class StelleEntityImpl extends AbstractGameEntity implements Enemy {

    private static final int DEFAULT_HP_STELLE = 40;
    private static final int TIME_TO_SHOOT = 2000;
    private static final double DIMENSION_PROPORTION_STELLE = 0.04;
    private static final int STANDARD_SIZE = 800;
    private static final int SCORE = 100;
    private static final double STANDARD_SPEED_STELLE = 0;
    private static final int CONTACT_DAMAGE = 20;

    /**
     * Construct a new enemy Stelle.
     * 
     * @param pos       - the initial position of the enemy as a {@link P2d}
     * @param vel       - the initial velocity of the enemy as a {@link V2d}
     * @param fieldSize - the game resolution used to calculate the enemy's
     *                  dimension
     */
    public StelleEntityImpl(final P2d pos, final V2d vel, final Dimension2D fieldSize) {
        super(GameEntityType.STELLA, pos, vel, DEFAULT_HP_STELLE,
                STANDARD_SPEED_STELLE * fieldSize.getWidth() / STANDARD_SIZE,
                new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTION_STELLE,
                        fieldSize.getWidth() * DIMENSION_PROPORTION_STELLE));

        this.startShooterTimer();
    }

    @Override
    public final void update(final Optional<P2d> newPosition) {
        super.update(newPosition);
    }

    @Override
    public final int getScore() {
        return SCORE;
    }

    @Override
    public final void setDimension(final Dimension2D dimension) {
        this.resizeUpdate(dimension, STANDARD_SPEED_STELLE, DIMENSION_PROPORTION_STELLE);
    }

    @Override
    public final int getContatcDamage() {
        return CONTACT_DAMAGE;
    }

    /**
     *{@inheritDoc}
     */
    @Override
    protected Optional<Integer> getReloadTime() {
        return Optional.of(TIME_TO_SHOOT);
    }

}
