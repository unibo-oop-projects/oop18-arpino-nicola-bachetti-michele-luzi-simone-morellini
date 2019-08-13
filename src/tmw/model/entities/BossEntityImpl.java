package tmw.model.entities;

import java.util.Optional;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

public class BossEntityImpl extends AbstractGameEntity implements BossEntity {

    private static final int DEFAULT_HP_BOSS = 200;
    private static final int TIME_TO_SHOOT = 60;
    private static final int TIME_TO_CHARGE = 800;
    private static final double DIMENSION_PROPORTION_BOSS = 0.08;
    private static final int DEFAULT_RELOAD_TIME = 2;
    private static final double STANDARD_SPEED_BOSS = 2;
    private static final int SCORE = 1000;
    private static final int CONTACT_DAMAGE = 50;

    private int timeToShoot;
    private int timeTocharge;
    private int reloadTime;
    private boolean isCharging;

    public BossEntityImpl(final P2d pos, final V2d vel, final Dimension2D fieldSize) {
        super(GameEntityType.BOSS, pos, vel, DEFAULT_HP_BOSS, STANDARD_SPEED_BOSS, new Dimension2D(
                fieldSize.getWidth() * DIMENSION_PROPORTION_BOSS, fieldSize.getWidth() * DIMENSION_PROPORTION_BOSS));

        this.timeToShoot = TIME_TO_SHOOT;
        this.timeTocharge = TIME_TO_CHARGE;
        this.reloadTime = DEFAULT_RELOAD_TIME;
        this.isCharging = false;
    }

    @Override
    public void update(final Optional<P2d> newPosition) {
        if (newPosition.isPresent()) {
            this.setPos(newPosition.get());
        }
        this.timeToShoot -= this.reloadTime;

        if (!this.isCharging) {
            this.timeTocharge--;
        }
    }

    @Override
    public boolean readyToShoot() {
        return this.timeToShoot < 0;
    }

    @Override
    public void shoot() {
        this.timeToShoot = TIME_TO_SHOOT;
    }

    @Override
    public int getScore() {
        return SCORE;
    }

    @Override
    public void setDimension(final Dimension2D dimension) {
        this.dimension = new Dimension2D(DIMENSION_PROPORTION_BOSS * dimension.getWidth(),
                DIMENSION_PROPORTION_BOSS * dimension.getHeight());
    }

    @Override
    public int getContatcDamage() {
        return CONTACT_DAMAGE;
    }

    public void setChargeSpeed() {
        this.setSpeed(STANDARD_SPEED_BOSS * 2);
    }

    public void setNormalSpeed() {
        this.setSpeed(STANDARD_SPEED_BOSS);
    }

    @Override
    public boolean readyToCharge() {
        return this.timeTocharge < 0;
    }

    @Override
    public void charge() {
        this.timeTocharge = TIME_TO_CHARGE;
        this.isCharging = true;
        this.setChargeSpeed();
    }

    @Override
    public void stopCharge() {
        this.isCharging = false;
        this.setNormalSpeed();
    }

}
