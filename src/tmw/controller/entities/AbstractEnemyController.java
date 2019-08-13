package tmw.controller.entities;

import java.util.Optional;

import tmw.common.EntityDirection;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.Obstacle;
import tmw.model.entities.Enemy;

public abstract class AbstractEnemyController<T extends Enemy> implements EntityController<T> {

    private final WorldController worldController;
    private final T enemy;
    private V2d movementDirection;
    private final IntersectChecker checker;

    private static final int GOING_DOWN = 0;
    private static final int GOING_LEFT = 1;
    private static final int GOING_UP = 2;
    private static final int GOING_RIGHT = 3;

    public AbstractEnemyController(WorldController worldController, T enemy) {
        this.worldController = worldController;
        this.enemy = enemy;
        this.checker = new IntersectChecker(this.enemy.getCurrentPos(), this.enemy.getDimension());
        this.movementDirection = new V2d(0, 0);
    }

    @Override
    public void update(final double dt) {
        if (this.enemy.isAlive()) {
            this.movementDirection = this.getNewMovementDirection().getNormalized();
            this.enemy.setVel(this.movementDirection);
            final P2d newPosition = this.enemy.getCurrentPos()
                    .sum(this.enemy.getCurrentVel().mul(this.enemy.getSpeed()));

            Optional<P2d> updatePosition = this.isPositionClear(newPosition) ? Optional.of(newPosition)
                    : Optional.empty();

            this.enemy.update(updatePosition);

            if (this.enemy.intersect(this.getWorldController().getPlayer().getEntity())) {
                this.getWorldController().getPlayer().getEntity().takeDamage(this.enemy.getContatcDamage());
            }

            if (this.readyToAttack()) {
                this.attack();
            }

        } else {
            this.delete();
        }
    }

    @Override
    public void draw() {
        final double vx = this.movementDirection.getX();
        final double vy = this.movementDirection.getY();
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
            if (Math.abs(vx) > Math.abs(vy)) {
                dir = GOING_LEFT;
            } else if (vy >= 0) {
                dir = GOING_DOWN;
            } else {
                dir = GOING_UP;
            }
        }

        try {
            this.getWorldController().getView().render(this.enemy, EntityDirection.getDirection(dir),
                    this.enemy.getBoundary());
        } catch (IllegalArgumentException e) {
            // AGGIUNGERE LA GESTIONE DELL'ERRORE
        }
    }

    @Override
    public T getEntity() {
        return this.enemy;
    }

    /**
     * @return the worldController
     */
    public WorldController getWorldController() {
        return worldController;
    }

    @Override
    public void delete() {
        this.getWorldController().removeEntityController(this);
        this.getWorldController().incrementScore(this.enemy.getScore());
    }

    private boolean isPositionClear(final P2d newPosition) {

        if ((newPosition.getX() + this.getEntity().getBoundary().getWidth()) > this.getWorldController().getGameWorld()
                .getWorldArea().getWidth()
                || (newPosition.getY() + this.getEntity().getBoundary().getHeight()) > this.getWorldController()
                        .getGameWorld().getWorldArea().getHeight()
                || newPosition.getX() < 0 || newPosition.getY() < 0) {
            return false;
        }

        this.checker.setPos(newPosition);

        for (final Obstacle obs : this.getWorldController().getObstacleLoaded()) {
            if (obs.intersect(this.checker)) {
                return false;
            }
        }

        return true;
    }

    protected abstract boolean readyToAttack();

    protected abstract void attack();

    protected abstract V2d getNewMovementDirection();

}
