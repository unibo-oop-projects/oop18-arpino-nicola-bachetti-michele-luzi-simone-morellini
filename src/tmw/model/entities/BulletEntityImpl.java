package tmw.model.entities;

import java.util.Optional;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

public class BulletEntityImpl extends AbstractGameEntity implements BulletEntity {

    private final static int DEFAULT_LIFE_BULLET = 1;
    private final static double DIMENSION_PROPORTIONS_BULLET = 0.03;
    private final static int DEFAULT_DAMAGE = 20;
    private final static double STANDARD_SPEED_BULLET = 5;

    private final int damage;

    public BulletEntityImpl(final GameEntityType type, final P2d pos, final V2d vel, final Dimension2D fieldSize,
            final int damage) {
        super(type, pos, vel, DEFAULT_LIFE_BULLET, STANDARD_SPEED_BULLET,
                new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTIONS_BULLET,
                        fieldSize.getWidth() * DIMENSION_PROPORTIONS_BULLET));
        this.damage = damage;
    }

    public BulletEntityImpl(final P2d pos, final V2d vel, final Dimension2D fieldSize) {
        this(GameEntityType.BULLET, pos, vel, fieldSize, DEFAULT_DAMAGE);
    }

    @Override
    public void update(final Optional<P2d> newPosition) {
        if (newPosition.isPresent()) {
            this.setPos(newPosition.get());
        }
    }

    @Override
    public int getDamage() {
        return this.damage;
    }

    @Override
    public void shoot() {
    }

    @Override
    public boolean readyToShoot() {
        return false;
    }

    @Override
    public int getLife() {
        return this.hp;
    }

    @Override
    public final void setDimension(final Dimension2D dimension) {
        this.dimension = new Dimension2D(DIMENSION_PROPORTIONS_BULLET * dimension.getWidth(),
                DIMENSION_PROPORTIONS_BULLET * dimension.getWidth());
    }

}
