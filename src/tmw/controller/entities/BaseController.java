package tmw.controller.entities;

import tmw.controller.MainController;
import tmw.controller.world.WorldController;
import tmw.model.GameEntity;
public abstract class BaseController implements EntityController {

	private final WorldController worldController;
	private final GameEntity entity;
	private final MainController mainController;
	
	private final static int GOING_DOWN = 0;
	private final static int GOING_LEFT = 1;
	private final static int GOING_UP = 2;
	private final static int GOING_RIGHT = 3;
	
	
	
	public BaseController(final WorldController worldController, final GameEntity entity, final MainController mainController) {
		this.worldController = worldController;
		this.entity = entity;
		this.mainController = mainController;
	}

	@Override
	public abstract void update();

	@Override
	public void draw() {
		double vx = this.entity.getCurrentVel().getX();
		double vy = this.entity.getCurrentVel().getY();
		if(vx > 0) {
			if(vx > Math.abs(vy)) {
				this.mainController.getView().render(utilities.ImageUtility.getAbbraccioImages().get(GOING_RIGHT), this.entity.getBoundary());
				//this.mainController.getView().render(this.entity.getClass(), EntityMovement.GOING_RIGHT, this.entity.getBoundary());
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
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delete() {
		// TODO Auto-generated method stub

	}

}
