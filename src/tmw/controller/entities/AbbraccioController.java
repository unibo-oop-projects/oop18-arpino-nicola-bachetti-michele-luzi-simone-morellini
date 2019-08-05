package tmw.controller.entities;

import tmw.common.*;
import tmw.controller.world.WorldController;
import tmw.model.entities.AbbraccioEntityImpl;
import tmw.model.entities.Enemy;

public class AbbraccioController extends AbstractController implements EnemyController{
	
	public AbbraccioController(final WorldController worldController, final P2d pos) {
		super(worldController, new AbbraccioEntityImpl(pos, new V2d(0, 0), worldController.getView().getGameRes()));
	}

	//POTREBBE SERVIRE NORMALIZZARE
	@Override
	public void update(double dt) {
		this.worldController.getGameWorld().getPlayer().ifPresent(x -> {
			this.entity.setVel(new V2d(this.entity.getCurrentPos(), x.getCurrentPos()).mul(dt));
			this.entity.update(this.entity.getCurrentPos().sum(this.entity.getCurrentVel()));
			System.out.println(this.entity.getCurrentPos());
		});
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
	public void shoot() {}

}
