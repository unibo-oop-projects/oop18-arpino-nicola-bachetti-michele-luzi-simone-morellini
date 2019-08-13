package tmw.controller.entities;

import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.entities.Enemy;

public class EnemyController extends AbstractEnemyController<Enemy> {

    public EnemyController(WorldController worldController, Enemy enemy) {
        super(worldController, enemy);
    }

    @Override
    protected V2d getNewMovementDirection() {
        return new V2d(this.getEntity().getCentralPosition(),
                this.getWorldController().getPlayer().getEntity().getCentralPosition());
    }

    @Override
    protected boolean readyToAttack() {
        return this.getEntity().readyToShoot();
    }

    @Override
    protected void attack() {
        this.getEntity().shoot();
        this.getWorldController().addBullet(new EnemyBulletController(getWorldController(),
                this.getEntity().getCentralPosition(), this.getNewMovementDirection()));
    }

}
