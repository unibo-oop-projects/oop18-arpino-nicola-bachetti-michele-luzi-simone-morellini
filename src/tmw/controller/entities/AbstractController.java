package tmw.controller.entities;

import tmw.common.EntityDirection;
import tmw.controller.MainController;
import tmw.controller.world.WorldController;
import tmw.model.GameEntity;

public abstract class AbstractController implements EntityController {

	protected final WorldController worldController;
	protected final GameEntity entity;
	protected final MainController mainController;
	
	private final static int GOING_DOWN = 0;
	private final static int GOING_LEFT = 1;
	private final static int GOING_UP = 2;
	private final static int GOING_RIGHT = 3;
	
	public AbstractController(final MainController mainController, final WorldController worldController, final GameEntity entity) {
		this.worldController = worldController;
		this.entity = entity;
		this.mainController = mainController;
	}

	@Override
	public void draw() {
		double vx = this.entity.getCurrentVel().getX();
		double vy = this.entity.getCurrentVel().getY();
		int dir = 0;
		
		if(vx > 0) {
			if(vx > Math.abs(vy)) {
				dir = GOING_RIGHT;
			} else if (vy > 0){
				dir = GOING_UP;
			} else {
				dir = GOING_DOWN;
			}
		} else {
			if(Math.abs(vx) > Math.abs(vy)) {
				dir = GOING_LEFT;
			} else if (vy > 0){
				dir = GOING_UP;
			} else {
				dir = GOING_DOWN;
			}
		}
		
		try {
			this.mainController.getView().render(this.entity, EntityDirection.getDirection(dir), this.entity.getBoundary());
		} catch(IllegalArgumentException e) {
			//AGGIUNGERE LA GESTIONE DELL'ERRORE
		}
	}

	@Override
	public GameEntity getEntity() {
		return this.entity;
	}

	@Override
	public abstract void delete();

	@Override
	public abstract void update();

}
