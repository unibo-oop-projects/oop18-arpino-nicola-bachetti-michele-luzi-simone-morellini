package tmw.controller.entities;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.entities.BulletEntityImpl;

public class BulletController extends AbstractController {

	public BulletController(final WorldController worldController, final P2d pos, final V2d vel) {
		super(worldController, new BulletEntityImpl(pos, vel, worldController.getView().getGameRes()));
	}

	@Override
	public void update() {
		this.entity.update(this.entity.getCurrentPos().sum(this.entity.getCurrentVel()));
		System.out.println(this.entity.getCurrentPos());
	}

	@Override
	public void delete() {
		this.worldController.removeBullet(this);
	}

}
