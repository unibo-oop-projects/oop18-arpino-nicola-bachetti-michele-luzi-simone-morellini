package tmw.model.entities;

import java.util.Optional;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

/**
 * This Class represents the enemy Abbraccio; this particular entity run across
 * the map try to catch the main character.
 */
public class AbbraccioEntityImpl extends AbstractGameEntity implements Enemy {

    private static final int DEFAULT_HP_ABBRACCIO = 60;
    private static final double DIMENSION_PROPORTION_ABBRACCIO = 0.04;
    private static final double STANDARD_SPEED_ABBRACCIO = 1.5;
    private static final int STANDARD_SIZE = 800;
    private static final int SCORE = 200;
    private static final int CONTACT_DAMAGE = 10;

    /**
     * Construct a new enemy Abbraccio.
     * 
     * @param pos       - the initial position of the enemy as a {@link P2d}
     * @param vel       - the initial velocity of the enemy as a {@link V2d}
     * @param fieldSize - the game resolution used to calculate the enemy's
     *                  dimension
     */
    public AbbraccioEntityImpl(final P2d pos, final V2d vel, final Dimension2D fieldSize) {
        super(GameEntityType.ABBRACCIO, pos, vel, DEFAULT_HP_ABBRACCIO,
                ((STANDARD_SPEED_ABBRACCIO * fieldSize.getWidth()) / STANDARD_SIZE),
                new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTION_ABBRACCIO,
                        fieldSize.getWidth() * DIMENSION_PROPORTION_ABBRACCIO));
    }

    @Override
    public final void update(final Optional<P2d> newPosition) {
        if (newPosition.isPresent()) {
            this.setPos(newPosition.get());
        }
    }

    @Override
    public final int getScore() {
        return SCORE;
    }

    @Override
    public void shoot() {
    }

    @Override
    public final boolean readyToShoot() {
        return false;
    }

    @Override
    public final void setDimension(final Dimension2D dimension) {
        this.dimension = new Dimension2D(DIMENSION_PROPORTION_ABBRACCIO * dimension.getWidth(),
                DIMENSION_PROPORTION_ABBRACCIO * dimension.getWidth());
        this.setPos(new P2d(this.getCurrentPos().getX() * dimension.getWidth() / STANDARD_SIZE, this.getCurrentPos().getY() * dimension.getWidth() / STANDARD_SIZE));
        this.setSpeed((STANDARD_SPEED_ABBRACCIO * dimension.getWidth()) / STANDARD_SIZE);
    }

    @Override
    public final int getContatcDamage() {
        return CONTACT_DAMAGE;
    }
}
