package tmw.controller.entities;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.Obstacle;
import tmw.model.entities.BulletEntityImpl;

public class EnemyBulletController extends BulletController {

    public EnemyBulletController(final WorldController worldController, final P2d pos, final V2d vel) {
        super(worldController, new BulletEntityImpl(pos, vel, worldController.getView().getGameRes()));
    }

    @Override
    protected boolean checkPosition(final P2d newPosition) {
        if ((newPosition.getX() + this.getEntity().getBoundary().getWidth()) > this.getWorldController().getGameWorld()
                .getWorldArea().getWidth()
                || (newPosition.getY() + this.getEntity().getBoundary().getHeight()) > this.getWorldController()
                        .getGameWorld().getWorldArea().getHeight()
                || newPosition.getX() < 0 || newPosition.getY() < 0) {
            return false;
        }

        for (final Obstacle o : this.getWorldController().getObstacleLoaded()) {
            if (o.intersect(this.getEntity())) {
                return false;
            }
        }

        if (this.getWorldController().getPlayer().getEntity().intersect(this.getEntity())) {
            this.getWorldController().getPlayer().getEntity().takeDamage(this.getEntity().getDamage());
            return false;
        }

        return true;
    }

}
