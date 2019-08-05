package tmw.controller.entities;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.MainController;
import tmw.controller.world.WorldController;
import tmw.model.entities.BulletEntityImpl;

public class BulletController extends AbstractController {

	public BulletController(final MainController mainController, final WorldController worldController, final P2d pos, final V2d vel,final Dimension2D fieldSize) {
		super(mainController, worldController, new BulletEntityImpl(pos, vel, fieldSize));
	}

	@Override
	public void update() {
		this.entity.update(this.entity.getCurrentPos().sum(this.entity.getCurrentVel()));
	}

	@Override
	public void delete() {
		//this.worldController.removeBullet(this.entity);
	}

}
