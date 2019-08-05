package tmw.controller.entities;

import javafx.geometry.Dimension2D;
import tmw.common.*;
import tmw.controller.MainController;
import tmw.controller.world.WorldController;
import tmw.model.entities.AbbraccioEntityImpl;
import tmw.model.entities.Enemy;

public class AbbraccioController extends AbstractController implements EnemyController{
	
	public AbbraccioController(final MainController mainController, final WorldController worldController, final P2d pos, final Dimension2D fieldSize) {
		super(mainController, worldController, new AbbraccioEntityImpl(pos, new V2d(0, 0), fieldSize));
	}

	//POTREBBE SERVIRE NORMALIZZARE
	@Override
	public void update() {
		this.worldController.getGameWorld().getPlayer().ifPresent(x -> {
			this.entity.setVel(new V2d(this.entity.getCurrentPos(), x.getCurrentPos()));
			this.entity.update(this.entity.getCurrentPos().sum(this.entity.getCurrentVel()));
		});;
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
