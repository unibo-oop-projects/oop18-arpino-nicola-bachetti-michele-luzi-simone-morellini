package tmw.controller.entities;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import tmw.common.V2d;
import tmw.controller.MainController;
import tmw.controller.world.WorldController;
import tmw.model.GameEntity;
import tmw.model.entities.AbbraccioEntity;
import tmw.model.entities.AbbraccioEntityImpl;

public class AbbraccioController implements EntityController {

	private final WorldController worldController;
	private final AbbraccioEntity entity;
	private final MainController mainController;
	
	public AbbraccioController(final MainController mainController,final WorldController worldController, Point2D pos, Dimension2D fieldSize) {
		this.mainController = mainController;
		this.worldController = worldController;
		this.entity = new AbbraccioEntityImpl(pos, new V2d(0, 0), fieldSize);
	}
	
	
	//POTREBBE SERVIRE NORMALIZZARE
	@Override
	public void update() {
		this.worldController.getGameWorld().getPlayer().ifPresent(x -> {
			this.entity.setVel(new V2d(this.entity.getCurrentPos(), x.getCurrentPos()));
			this.entity.update(new Point2D(this.entity.getCurrentPos().getX() + this.entity.getCurrentVel().getX(), 
										   this.entity.getCurrentPos().getY() + this.entity.getCurrentVel().getY()));
		});;
	}

	@Override
	public void draw() {
		this.mainController.getView().render(utilities.ImageUtility.getAbbraccioImages().get(0), this.entity.getBoundar);
	}

	@Override
	public GameEntity getEntity() {
		return this.entity;
	}

	@Override
	public void delete() {
		
	}

}
