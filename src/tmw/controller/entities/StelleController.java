package tmw.controller.entities;

import javafx.geometry.Dimension2D;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.MainController;
import tmw.controller.world.WorldController;
import tmw.model.entities.Enemy;
import tmw.model.entities.StelleEntityImpl;

public class StelleController extends AbstractController implements EnemyController{
	
	public StelleController(final MainController mainController, final WorldController worldController, final P2d pos, final Dimension2D fieldSize) {
		super(mainController, worldController, new StelleEntityImpl(pos, new V2d(0, 0), fieldSize));
	}

	@Override
	public void update() {
		this.worldController.getGameWorld().getPlayer().ifPresent(x -> {
			this.entity.setVel(new V2d(this.entity.getCurrentPos(), x.getCurrentPos()));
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
	public void shoot() {
		if(this.readyToShoot()) {
			//this.worldController.addBullet(new BulletController(mainController, worldController, this.entity.getCurrentPos(), this.entity.getCurrentVel(), fieldSize))
		}
	}

}
