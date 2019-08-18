package tmw.model.entities;

import java.util.Optional;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

/**
 * This Class is the implementation of the MilkEntity interface.
 */
public class MilkEntityImpl extends AbstractGameEntity implements MilkEntity {

    private static final int DEFAULT_HP_MILK = 200;
    private static final int TIME_TO_SHOOT = 10;
    private static final int INVULNERABILITY_TIME = 40;
    private static final double DIMENSION_PROPORTION_MILK = 0.04;
    private static final int STANDARD_SIZE = 800;
    private static final int DEFAULT_RELOAD_TIME = 2;
    private static final int DEFAULT_DAMAGE = 20;
    private static final double STANDARD_SPEED_MILK = 5;

    private int timeToShoot;
    private int reloadTime;
    private int damage;
    private double normalSpeed;
    private boolean isInvulnerable;
    private int invulnerabiltyTime;

    /**
     * Construct a new main character.
     * 
     * @param pos       - the initial position of the main character as a
     *                  {@link P2d}
     * @param vel       - the initial velocity of the main character as a
     *                  {@link V2d}
     * @param fieldSize - the game resolution used to calculate the main character's
     *                  dimension
     */
    public MilkEntityImpl(final P2d pos, final V2d vel, final Dimension2D fieldSize) {
        super(GameEntityType.MILK, pos, vel, DEFAULT_HP_MILK,
                STANDARD_SPEED_MILK * fieldSize.getWidth() / STANDARD_SIZE,
                new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTION_MILK,
                        fieldSize.getWidth() * DIMENSION_PROPORTION_MILK));

        this.timeToShoot = TIME_TO_SHOOT;
        this.reloadTime = DEFAULT_RELOAD_TIME;
        this.damage = DEFAULT_DAMAGE;
        this.normalSpeed = this.getSpeed();
        this.isInvulnerable = false;
        this.invulnerabiltyTime = INVULNERABILITY_TIME;
    }

    @Override
    public final void shoot() {
        if (this.readyToShoot()) {
            this.timeToShoot = TIME_TO_SHOOT;
        }
    }

    @Override
    public final boolean isThisTheEnd() {
        return !this.isAlive();
    }

    @Override
    public final void update(final Optional<P2d> newPosition) {
        super.update(newPosition);
        this.timeToShoot -= this.reloadTime;

        if (this.isInvulnerable) {
            this.invulnerabiltyTime--;
            if (this.invulnerabiltyTime <= 0) {
                this.invulnerabiltyTime = INVULNERABILITY_TIME;
                this.isInvulnerable = false;
            }
        }
    }

    @Override
    public final void heal(final int amount) {
        if (this.getCurrentHealth() + amount > DEFAULT_HP_MILK) {
            this.setHp(DEFAULT_HP_MILK);
        } else {
            this.setHp(this.getCurrentHealth() + amount);
        }
    }

    @Override
    public final boolean readyToShoot() {
        return this.timeToShoot < 0;
    }

    @Override
    public final void takeDamage(final int damage) {
        if (!this.isInvulnerable) {
            this.isInvulnerable = true;
            super.takeDamage(damage);
        }
    }

    @Override
    public final void setTimeForReload(final int timeForReload) {
        this.reloadTime = timeForReload;
    }

    @Override
    public final void setDefaultTimeForReload() {
        this.reloadTime = DEFAULT_RELOAD_TIME;
    }

    @Override
    public final int getTimeForReload() {
        return this.reloadTime;
    }

    @Override
    public final void setDefaultDamage() {
        this.damage = DEFAULT_DAMAGE;
    }

    @Override
    public final void setDamage(final int newDamage) {
        this.damage = newDamage;
    }

    @Override
    public final int getDefaultDamage() {
        return DEFAULT_DAMAGE;
    }

    @Override
    public final int getMaxHp() {
        return DEFAULT_HP_MILK;
    }

    @Override
    public final double getDefaultSpeed() {
        return this.normalSpeed;
    }

    @Override
    public final int getDamage() {
        return this.damage;
    }

    @Override
    public final int getDefaultTimeForReload() {
        return DEFAULT_RELOAD_TIME;
    }

    @Override
    public final void setDefaultSpeed() {
        this.setSpeed(this.normalSpeed);
    }

    @Override
    public final void setDimension(final Dimension2D dimension) {
        this.resizeUpdate(dimension, STANDARD_SPEED_MILK, DIMENSION_PROPORTION_MILK);
        this.normalSpeed = this.getSpeed();
    }
}
