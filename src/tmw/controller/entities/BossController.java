package tmw.controller.entities;

import java.util.Random;

import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.entities.BossEntity;

public class BossController extends AbstractEnemyController<BossEntity> {

    private static final int TIME_TO_CHANGE_DIRECTION = 100;
    private static final int CHARGING_TIME = 100;

    private final Random velXGenerator;
    private final Random velYGenerator;
    private V2d newDirection;
    private int timerForDirection;
    private int chargingTime;
    private boolean isCharging;

    public BossController(WorldController worldController, BossEntity enemy) {
        super(worldController, enemy);

        this.velXGenerator = new Random();
        this.velYGenerator = new Random();
        this.changeDirection();
        this.timerForDirection = TIME_TO_CHANGE_DIRECTION;
        this.chargingTime = CHARGING_TIME;
        this.isCharging = false;
    }

    @Override
    public void update(double dt) {
        timerForDirection--;

        if (this.isCharging) {
            this.chargingTime--;
            if (this.chargingTime < 0) {
                this.getEntity().stopCharge();
                this.isCharging = false;
            }
        }
        super.update(dt);
    }

    @Override
    protected V2d getNewMovementDirection() {
        if (this.isCharging) {
            return this.directionToMilk();
        }

        if (timerForDirection <= 0) {
            this.changeDirection();
            this.timerForDirection = TIME_TO_CHANGE_DIRECTION;
        }
        return this.newDirection;
    }

    private void changeDirection() {
        this.newDirection = new V2d(this.velXGenerator.nextInt(), this.velYGenerator.nextInt());
    }

    @Override
    protected boolean readyToAttack() {
        if (this.getEntity().readyToCharge()) {
            this.isCharging = true;
            this.chargingTime = CHARGING_TIME;
            this.getEntity().charge();
        }
        return this.isCharging || this.getEntity().readyToShoot();
    }

    @Override
    protected void attack() {
        if (!isCharging) {
            this.getEntity().shoot();
            this.getWorldController().addBullet(new EnemyBulletController(getWorldController(),
                    this.getEntity().getCentralPosition(), this.directionToMilk()));
        }
    }

    private V2d directionToMilk() {
        return new V2d(this.getEntity().getCentralPosition(),
                this.getWorldController().getPlayer().getEntity().getCentralPosition());
    }

}
