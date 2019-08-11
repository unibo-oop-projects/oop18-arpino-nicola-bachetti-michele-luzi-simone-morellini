package tmw.model.entities;

import java.util.Optional;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

public class MilkEntityImpl extends AbstractGameEntity implements MilkEntity {

    private static final int DEFAULT_HP_MILK = 100;
    private static final int TIME_TO_SHOOT = 10;
    private static final double DIMENSION_PROPORTION_MILK = 0.04;
    private static final int DEFAULT_RELOAD_TIME = 2;
    private static final int DEFAULT_DAMAGE = 20;
    private static final double STANDARD_SPEED_MILK = 5;

    private int timeToShoot;
    private int reloadTime;
    private int damage;

    public MilkEntityImpl(final P2d pos, final V2d vel, final Dimension2D fieldSize) {
        super(GameEntityType.MILK, pos, vel, DEFAULT_HP_MILK, STANDARD_SPEED_MILK, new Dimension2D(
                fieldSize.getWidth() * DIMENSION_PROPORTION_MILK, fieldSize.getWidth() * DIMENSION_PROPORTION_MILK));

        this.timeToShoot = TIME_TO_SHOOT;
        this.reloadTime = DEFAULT_RELOAD_TIME;
        this.damage = DEFAULT_DAMAGE;
    }

    @Override
    public void shoot() {
        if (this.readyToShoot()) {
            this.timeToShoot = TIME_TO_SHOOT;
        }
    }

    @Override
    public boolean thisIsTheEnd() {
        return this.isAlive();
    }

    @Override
    public void update(final Optional<P2d> newPosition) {
        if (newPosition.isPresent()) {
            this.setPos(newPosition.get());
        }
        this.timeToShoot -= this.reloadTime;
    }

    @Override
    public void heal(int amount) {
        this.hp += amount;
        if (this.hp > DEFAULT_HP_MILK) {
            this.hp = DEFAULT_HP_MILK;
        }
    }

    @Override
    public boolean readyToShoot() {
        return this.timeToShoot < 0;
    }

    @Override
    public void setTimeForReload(int timeForReload) {
        this.reloadTime = timeForReload;
    }

    @Override
    public void setDefaultTimeForReload() {
        this.reloadTime = DEFAULT_RELOAD_TIME;
    }

    @Override
    public int getTimeForReload() {
        return this.reloadTime;
    }

    @Override
    public void setDefaultDamage() {
        this.damage = DEFAULT_DAMAGE;
    }

    @Override
    public void setDamage(int newDamage) {
        this.damage = newDamage;
    }

    @Override
    public int getDefaultDamage() {
        return DEFAULT_DAMAGE;
    }

    @Override
    public int getMaxHp() {
        return DEFAULT_HP_MILK;
    }

    @Override
    public double getDefaultSpeed() {
        return STANDARD_SPEED_MILK;
    }

    @Override
    public int getDamage() {
        return this.damage;
    }

    @Override
    public int getDefaultTimeForReload() {
        return DEFAULT_RELOAD_TIME;
    }

    @Override
    public void setDefaultSpeed() {
        this.setSpeed(STANDARD_SPEED_MILK);
    }

    @Override
    public void setDimension(final Dimension2D dimension) {
        this.dimension = new Dimension2D(DIMENSION_PROPORTION_MILK * dimension.getWidth(),
                DIMENSION_PROPORTION_MILK * dimension.getWidth());
    }
}
