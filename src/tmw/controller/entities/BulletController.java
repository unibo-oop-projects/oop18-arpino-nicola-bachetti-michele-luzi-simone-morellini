package tmw.controller.entities;

import java.util.Optional;

import tmw.common.P2d;
import tmw.controller.world.WorldController;
import tmw.model.entities.BulletEntity;
import tmw.model.GameEntity;

public abstract class BulletController implements EntityController {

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
//        if ((newPosition.getX() + this.getBullet().getBoundary().getWidth()) > this.getWorldController().getGameWorld()
//                .getWorldArea().getWidth()
//                || (newPosition.getY() + this.getBullet().getBoundary().getHeight()) > this.getWorldController().getGameWorld()
//                        .getWorldArea().getHeight()
//                || newPosition.getX() < 0 || newPosition.getY() < 0) {
//        }
        
        if (this.checkPosition(newPosition)) {
            this.bullet.update(Optional.of(newPosition));
        } else {
            this.delete();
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

    protected BulletEntity getBullet() {
        return bullet;
    }

    protected WorldController getWorldController() {
        return worldController;
    }

    protected abstract boolean checkPosition(P2d newPosition);

}
