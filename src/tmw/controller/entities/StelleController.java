package tmw.controller.entities;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.entities.Enemy;
import tmw.model.entities.StelleEntityImpl;

public class StelleController extends AbstractController implements EnemyController{
	
	public StelleController(final WorldController worldController, final P2d pos) {
		super(worldController, new StelleEntityImpl(pos, new V2d(0, 0), worldController.getView().getGameRes()));
	}

	@Override
	public void update() {
		System.out.println("parto");
		this.worldController.getGameWorld().getPlayer().ifPresent(x -> {
			this.entity.setVel(new V2d(this.entity.getCurrentPos(), x.getCurrentPos()).getNormalized());
		});
		
		if(this.readyToShoot()) {
			this.shoot();
		}
	}

	@Override
	public void delete() {
		this.worldController.removeEntityController(this);
		this.worldController.incrementScore(((Enemy)this.entity).getScore());
	}

	@Override
	public boolean readyToShoot() {
		return this.entity.readyToShoot();
	}

	@Override
	public void shoot() {
		if(this.readyToShoot()) {
			this.entity.shoot();
			this.worldController.addBullet(new BulletController(this.worldController, this.entity.getCurrentPos(), this.entity.getCurrentVel()));
		}
	}

}
