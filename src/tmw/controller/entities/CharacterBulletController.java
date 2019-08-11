package tmw.controller.entities;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.GameEntity.GameEntityType;
import tmw.model.Obstacle;
import tmw.model.entities.BulletEntityImpl;

public class CharacterBulletController extends BulletController {

    public CharacterBulletController(final WorldController worldController, final P2d pos, final V2d vel,
            final int damage) {
        super(worldController, new BulletEntityImpl(GameEntityType.PLAYER_BULLET, pos, vel,
                worldController.getView().getGameRes(), damage));
    }

    @Override
    protected boolean checkPosition(final P2d newPosition) {
        if ((newPosition.getX() + this.getBullet().getBoundary().getWidth()) > this.getWorldController().getGameWorld()
                .getWorldArea().getWidth()
                || (newPosition.getY() + this.getBullet().getBoundary().getHeight()) > this.getWorldController()
                        .getGameWorld().getWorldArea().getHeight()
                || newPosition.getX() < 0 || newPosition.getY() < 0) {
            return false;
        }

        for (EntityController e : this.getWorldController().getEntitiesLoaded()) {
            if (e.getEntity().intersect(this.getBullet())) {
                e.getEntity().takeDamage(this.getBullet().getDamage());
                return false;
            }
        }

        for (Obstacle o : this.getWorldController().getObstacleLoaded()) {
            if (o.intersect(this.getBullet())) {
                return false;
            }
        }

        return true;
    }
}
