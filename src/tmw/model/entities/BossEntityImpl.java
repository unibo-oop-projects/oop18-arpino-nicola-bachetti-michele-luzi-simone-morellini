package tmw.model.entities;

import java.util.Optional;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

/**
 * This class is the implementation of the BossEntity interface and represents
 * the boss the game.
 *
 */
public class BossEntityImpl extends AbstractGameEntity implements BossEntity {

    private static final int DEFAULT_HP_BOSS = 200;
    private static final int TIME_TO_SHOOT = 200;
    private static final int TIME_TO_CHARGE = 800;
    private static final double DIMENSION_PROPORTION_BOSS = 0.08;
    private static final int STANDARD_SIZE = 800;
    private static final double STANDARD_SPEED_BOSS = 2;
    private static final int SCORE = 1000;
    private static final int CONTACT_DAMAGE = 5;

    private int timeToShoot;
    private int timeTocharge;
    private boolean isCharging;
    private double normalSpeed;

    /**
     * Construct a new boss.
     * 
     * @param pos       - the initial position of the boss as a {@link P2d}
     * @param vel       - the initial velocity of the boss as a {@link V2d}
     * @param fieldSize - the game resolution used to calculate the dimension of the
     *                  boss
     */
    public BossEntityImpl(final P2d pos, final V2d vel, final Dimension2D fieldSize) {
        super(GameEntityType.BOSS, pos, vel, DEFAULT_HP_BOSS,
                STANDARD_SPEED_BOSS * fieldSize.getWidth() / STANDARD_SIZE,
                new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTION_BOSS,
                        fieldSize.getWidth() * DIMENSION_PROPORTION_BOSS));

        this.timeToShoot = TIME_TO_SHOOT;
        this.timeTocharge = TIME_TO_CHARGE;
        this.normalSpeed = this.getSpeed();
        this.isCharging = false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update(final Optional<P2d> newPosition) {
        super.update(newPosition);
        this.timeToShoot--;

        if (!this.isCharging) {
            this.timeTocharge--;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean readyToShoot() {
        return this.timeToShoot < 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void shoot() {
        this.timeToShoot = TIME_TO_SHOOT;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getScore() {
        return SCORE;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setDimension(final Dimension2D dimension) {
        this.resizeUpdate(dimension, STANDARD_SPEED_BOSS, DIMENSION_PROPORTION_BOSS);
        this.normalSpeed = this.getSpeed();

        if (this.isCharging) {
            this.setSpeed(normalSpeed * 2);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getContatcDamage() {
        return CONTACT_DAMAGE;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean readyToCharge() {
        return this.timeTocharge < 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void charge() {
        this.timeTocharge = TIME_TO_CHARGE;
        this.isCharging = true;
        this.setChargeSpeed();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void stopCharge() {
        this.isCharging = false;
        this.setNormalSpeed();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isCharging() {
        return this.isCharging;
    }

    /**
     * Set the speed for the charge of the boss.
     */
    private void setChargeSpeed() {
        this.setSpeed(this.normalSpeed * 2);
    }

    /**
     * Set the speed to the normal value for the boss.
     */
    private void setNormalSpeed() {
        this.setSpeed(this.normalSpeed);
    }

}
