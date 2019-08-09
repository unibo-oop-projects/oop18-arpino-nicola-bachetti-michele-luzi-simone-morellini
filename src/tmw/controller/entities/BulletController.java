package tmw.controller.entities;

import tmw.common.P2d;
import tmw.controller.world.WorldController;
import tmw.model.entities.BulletEntity;
import tmw.model.GameEntity;

public class BulletController implements EntityController {

    private final WorldController worldController;
    private final BulletEntity bullet;

    public BulletController(WorldController worldController, BulletEntity bullet) {
        this.worldController = worldController;
        this.bullet = bullet;
    }

    @Override
    public void update(final double dt) {
        P2d newPosition = this.bullet.getCurrentPos()
                .sum(this.bullet.getCurrentVel().getNormalized().mul(this.bullet.getSpeed()));
        if ((newPosition.getX() + this.bullet.getDimension().getWidth()) > this.worldController.getGameWorld().getWorldArea().getWidth()
                || (newPosition.getY() + this.bullet.getDimension().getHeight()) > this.worldController.getGameWorld().getWorldArea().getHeight()
                || newPosition.getX() < 0 || newPosition.getY() < 0) {
            this.delete();
        } else {
            this.bullet.update(newPosition);
        }
    }

    @Override
    public void delete() {
        this.worldController.removeBullet(this);
    }

    @Override
    public void draw() {
        this.worldController.getView().render(this.bullet, this.bullet.getBoundary());
    }

    @Override
    public GameEntity getEntity() {
        return this.bullet;
    }

}
