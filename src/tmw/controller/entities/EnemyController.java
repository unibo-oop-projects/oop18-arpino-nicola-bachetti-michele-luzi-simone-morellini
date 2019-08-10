package tmw.controller.entities;

import tmw.common.EntityDirection;
import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.GameEntity;
import tmw.model.entities.Enemy;

public class EnemyController implements EntityController {

    private final WorldController worldController;
    private final Enemy enemy;
    private V2d directionToMilk;
    private final MilkController milk;

    private static final int GOING_DOWN = 0;
    private static final int GOING_LEFT = 1;
    private static final int GOING_UP = 2;
    private static final int GOING_RIGHT = 3;

    public EnemyController(WorldController worldController, Enemy enemy) {
        this.worldController = worldController;
        this.enemy = enemy;
        this.milk = this.worldController.getPlayer();
    }

    @Override
    public void update(final double dt) {
        this.directionToMilk = new V2d(this.enemy.getCentralPosition(), this.milk.getEntity()
                .getCentralPosition()).getNormalized();
        this.enemy.setVel(this.directionToMilk.mul(this.enemy.getSpeed()));
        this.enemy.update(this.enemy.getCurrentPos().sum(this.enemy.getCurrentVel()));

        if (this.readyToShoot()) {
            this.shoot();
        }
    }

    @Override
    public void draw() {
        final double vx = this.directionToMilk.getX();
        final double vy = this.directionToMilk.getY();
        int dir = 0;

        if (vx > 0) {
            if (vx >= Math.abs(vy)) {
                dir = GOING_RIGHT;
            } else if (vy > 0) {
                dir = GOING_DOWN;
            } else {
                dir = GOING_UP;
            }
        } else {
            if (Math.abs(vx) >= Math.abs(vy)) {
                dir = GOING_LEFT;
            } else if (vy > 0) {
                dir = GOING_DOWN;
            } else {
                dir = GOING_UP;
            }
        }

        try {
            this.worldController.getView().render(this.enemy, EntityDirection.getDirection(dir),
                    this.enemy.getBoundary());
        } catch (IllegalArgumentException e) {
            // AGGIUNGERE LA GESTIONE DELL'ERRORE
        }
    }

    @Override
    public GameEntity getEntity() {
        return this.enemy;
    }

    @Override
    public void delete() {
        this.worldController.removeEntityController(this);
        this.worldController.incrementScore(this.enemy.getScore());
    }

    private boolean readyToShoot() {
            return this.enemy.readyToShoot();
    }

    private void shoot() {
            this.enemy.shoot();
            this.worldController.addBullet(new EnemyBulletController(this.worldController, this.enemy.getCentralPosition(), this.directionToMilk));
    }
}
