package tmw.controller.entities;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.MainController;
import tmw.controller.world.WorldController;
import tmw.model.GameEntity;
import tmw.model.entities.StelleEntity;
import tmw.model.entities.StelleEntityImpl;

public class StelleController implements EntityController {
	
	private final WorldController worldController;
	private final StelleEntity entity;
	private final MainController mainController;
	
	private final static int GOING_DOWN = 0;
	private final static int GOING_LEFT = 1;
	private final static int GOING_UP = 2;
	private final static int GOING_RIGHT = 3;
	
	public StelleController(final MainController mainController,final WorldController worldController, P2d pos, Dimension2D fieldSize) {
		this.mainController = mainController;
		this.worldController = worldController;
		this.entity = new StelleEntityImpl(pos, new V2d(0, 0), fieldSize);
	}

	@Override
	public void update() {
		this.worldController.getGameWorld().getPlayer().ifPresent(x -> {
			this.entity.setVel(new V2d(this.entity.getCurrentPos(), x.getCurrentPos()));
		});
	}

	@Override
	public void draw() {
		double vx = this.entity.getCurrentVel().getX();
		double vy = this.entity.getCurrentVel().getY();
		if(vx > 0) {
			if(vx > Math.abs(vy)) {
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
	
	public boolean canShoot() {
		return this.entity.readyToShoot();
	}

}
