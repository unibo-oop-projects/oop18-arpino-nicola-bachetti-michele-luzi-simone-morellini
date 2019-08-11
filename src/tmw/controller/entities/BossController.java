package tmw.controller.entities;

import java.util.Optional;
import java.util.Random;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.GameEntity;
import tmw.model.Obstacle;
import tmw.model.entities.BossEntity;

public class BossController implements EntityController {

    private static final int TIME_TO_CHANGE = 20;

    private final BossEntity boss;
    private final WorldController worldController;
    private final IntersectChecker checker;
    private final Random velXGenerator;
    private final Random velYGenerator;
    private V2d newVelocity;
    private int timer;

    public BossController(BossEntity boss, WorldController worldController) {
        this.boss = boss;
        this.worldController = worldController;
        this.checker = new IntersectChecker(this.boss.getCurrentPos(), this.boss.getDimension());

        this.velXGenerator = new Random();
        this.velYGenerator = new Random();
        this.timer = 0;
    }

    @Override
    public void update(double dt) {
        if (this.boss.isAlive()) {

            this.boss.setVel(this.newVelocity);

            final P2d newPosition = this.boss.getCurrentPos()
                    .sum(this.boss.getCurrentVel().getNormalized().mul(this.boss.getSpeed()));

            if (this.isPositionClear(newPosition)) {
                this.boss.update(Optional.of(newPosition));
            } else {
                this.setNewVelocity();
            }

            if (this.worldController.getPlayer().getEntity().intersect(this.boss)) {
                this.worldController.getPlayer().getEntity().takeDamage(this.boss.getContatcDamage());
            }

        } else {
            this.delete();
        }
    }

    @Override
    public void draw() {
        // TODO Auto-generated method stub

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

    private void setNewVelocity() {
        this.timer = TIME_TO_CHANGE;
        this.newVelocity = new V2d(this.velXGenerator.nextDouble(), this.velYGenerator.nextDouble());
    }

    private boolean isPositionClear(final P2d newPosition) {

        if ((newPosition.getX() + this.boss.getBoundary().getWidth()) > this.worldController.getGameWorld()
                .getWorldArea().getWidth()
                || (newPosition.getY() + this.boss.getBoundary().getHeight()) > this.worldController.getGameWorld()
                        .getWorldArea().getHeight()
                || newPosition.getX() < 0 || newPosition.getY() < 0) {
            return false;
        }

        this.checker.setPos(newPosition);

        for (final Obstacle obs : this.worldController.getObstacleLoaded()) {
            if (obs.intersect(this.checker)) {
                return false;
            }
        }

        return true;

    }

}
