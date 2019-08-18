package tmw.controller.entities;

import java.util.Random;

import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.entities.BossEntity;

/**
 * This Class represents the controller for the boss of the game.
 */
public class BossController extends AbstractEnemyController<BossEntity> {

    private static final int TIME_TO_CHANGE_DIRECTION = 100;
    private static final int CHARGING_TIME = 100;

    private final Random velXGenerator;
    private final Random velYGenerator;
    private V2d newDirection;
    private int timerForDirection;
    private int chargingTime;
    //private boolean isCharging;

    /**
     * Construct a new boss controller.
     * 
     * @param worldController - The WorldController that is used by the controller
     *                        to communicate with the rest of the game
     * @param enemy           - The enemy that this controller has to handle
     */
    public BossController(final WorldController worldController, final BossEntity enemy) {
        super(worldController, enemy);

        this.velXGenerator = new Random();
        this.velYGenerator = new Random();
        this.changeDirection();
        this.timerForDirection = TIME_TO_CHANGE_DIRECTION;
        this.chargingTime = CHARGING_TIME;
        //this.isCharging = this.getEntity().isCharging();
    }

    /**
     * This class override the method update in {@link AbstractEnemyController}
     * because it needs to handle the charge phase of the boss.
     */
    @Override
    public void update(final double dt) {
        timerForDirection--;

        if (this.getEntity().isCharging()) {
            this.chargingTime--;
            if (this.chargingTime < 0) {
                this.getEntity().stopCharge();
                //this.isCharging = false;
            }
        }
        super.update(dt);
    }

    /**
     * Returns the movement direction that the boss has to follow. If the boss is
     * charging the main character this returns the direction to reach it, otherwise
     * a random direction is returned.
     */
    @Override
    protected V2d getNewMovementDirection() {
        if (this.getEntity().isCharging()) {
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

    /**
     * {@inheritDoc}
     */
    @Override
    protected boolean readyToAttack() {
        if (this.getEntity().readyToCharge()) {
            //this.isCharging = true;
            this.chargingTime = CHARGING_TIME;
            this.getEntity().charge();
        }
        return this.getEntity().isCharging() || this.getEntity().readyToShoot();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void attack() {
        if (!this.getEntity().isCharging()) {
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
