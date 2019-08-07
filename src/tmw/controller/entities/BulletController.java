package tmw.controller.entities;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.entities.BulletEntityImpl;
import tmw.model.GameEntity.GameEntityType;

public class BulletController extends AbstractController {

	public BulletController(final WorldController worldController, final P2d pos, final V2d vel) {
		super(worldController, new BulletEntityImpl(pos, vel, worldController.getView().getGameRes()));
	}
	
	public BulletController(final WorldController worldController, final P2d pos, final V2d vel, final int damage) {
		super(worldController, new BulletEntityImpl(GameEntityType.PLAYER_BULLET, pos, vel, worldController.getView().getGameRes(), damage));
	}

	@Override
	public void update(double dt) {
		P2d newPosition = this.entity.getCurrentPos().sum(this.entity.getCurrentVel().getNormalized().mul(this.entity.getSpeed()));
		if(newPosition.getX() > this.worldController.getGameWorld().getWorldArea().getWidth() ||
		   newPosition.getY() > this.worldController.getGameWorld().getWorldArea().getHeight() ||
		   newPosition.getX() < 0 ||
		   newPosition.getY() < 0) {
			this.delete();
		} else {
			this.entity.update(newPosition);
		}
	}

	@Override
	public void delete() {
		this.worldController.removeBullet(this);
	}

}
