package tmw.controller.entities;

import javafx.geometry.Dimension2D;
import javafx.scene.shape.Rectangle;
import tmw.common.*;
import tmw.controller.MainController;
import tmw.controller.world.WorldController;
import tmw.model.GameEntity;
import tmw.model.entities.AbbraccioEntity;
import tmw.model.entities.AbbraccioEntityImpl;

public class AbbraccioController implements EntityController {

	private final WorldController worldController;
	private final AbbraccioEntity entity;
	private final MainController mainController;
	
	private final static int GOING_DOWN = 0;
	private final static int GOING_LEFT = 1;
	private final static int GOING_UP = 2;
	private final static int GOING_RIGHT = 3;
	
	public AbbraccioController(final MainController mainController,final WorldController worldController, P2d pos, Dimension2D fieldSize) {
		this.mainController = mainController;
		this.worldController = worldController;
		this.entity = new AbbraccioEntityImpl(pos, new V2d(0, 0), fieldSize);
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
	public void draw() {
		double vx = this.entity.getCurrentVel().getX();
		double vy = this.entity.getCurrentVel().getY();
		if(vx > 0) {
			if(vx > Math.abs(vy)) {
				//LA MainViewImpl può usare tranquillamente il Rectangle2D
				this.mainController.getView().render(utilities.ImageUtility.getAbbraccioImages().get(GOING_RIGHT), this.entity.getBoundary());
				//this.mainController.getView().render(this.entity.getClass(), EntityMovement.GOING_RIGHT, this.entity.getCurrentPos());
			} else if (vy > 0){
				this.mainController.getView().render(utilities.ImageUtility.getAbbraccioImages().get(GOING_UP), this.entity.getBoundary());
			} else {
				this.mainController.getView().render(utilities.ImageUtility.getAbbraccioImages().get(GOING_DOWN), this.entity.getBoundary());
			}
		} else {
			if(Math.abs(vx) > Math.abs(vy)) {
				this.mainController.getView().render(utilities.ImageUtility.getAbbraccioImages().get(GOING_LEFT), this.entity.getBoundary());
			} else if (vy > 0){
				this.mainController.getView().render(utilities.ImageUtility.getAbbraccioImages().get(GOING_UP), this.entity.getBoundary());
			} else {
				this.mainController.getView().render(utilities.ImageUtility.getAbbraccioImages().get(GOING_DOWN), this.entity.getBoundary());
			}
		}
	}

	@Override
	public GameEntity getEntity() {
		return this.entity;
	}

	@Override
	public void delete() {
		
	}

}
