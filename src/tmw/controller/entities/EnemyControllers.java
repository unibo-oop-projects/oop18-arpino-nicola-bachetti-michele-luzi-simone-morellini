package tmw.controller.entities;

import tmw.common.EntityDirection;
import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.GameEntity;
import tmw.model.entities.Enemy;

public class EnemyControllers implements EntityController {

    private final WorldController worldController;
    private final Enemy enemy;
    private V2d characterPos;

    public EnemyControllers(WorldController worldController, Enemy enemy) {
        this.worldController = worldController;
        this.enemy = enemy;
    }

    @Override
    public void update(final double dt) {
        this.worldController.getGameWorld().getPlayer().ifPresent(x -> {
            this.characterPos = new V2d(this.enemy.getCentralPosition(), x.getCentralPosition()).getNormalized();
            this.enemy.setVel(this.characterPos.mul(this.enemy.getSpeed()));
            this.enemy.update(this.enemy.getCurrentPos().sum(this.enemy.getCurrentVel()));

            if(this.readyToShoot()) {
                this.shoot();
            }
        });
    }

    @Override
    public void draw() {
        final double vx = this.characterPos.getX();
        final double vy = this.characterPos.getY();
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
            this.worldController.getView().render(this.entity, EntityDirection.getDirection(dir),
                    this.entity.getBoundary());
        } catch (IllegalArgumentException e) {
            // AGGIUNGERE LA GESTIONE DELL'ERRORE
        }
    }

    @Override
    public GameEntity getEntity() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void delete() {
        // TODO Auto-generated method stub

    }

    private boolean readyToShoot() {
            return this.enemy.readyToShoot();
    }

    private void shoot() {
            this.enemy.shoot();
            this.worldController.addBullet(new BulletController(this.worldController, this.enemy.getCentralPosition(), this.characterPos));
    }

}
