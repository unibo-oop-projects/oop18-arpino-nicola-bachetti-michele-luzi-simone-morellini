package tmw.model.entities;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

public class BossEntity extends AbstractGameEntity implements Enemy, ShooterEntity, MovingEntity {

	private final static int DEFAULT_HP_BOSS = 200;
	private final static int TIME_TO_SHOOT = 60;
	private final static double DIMENSION_PROPORTION_BOSS = 0.08;
	private final static int DEFAULT_RELOAD_TIME = 2;
	
	private int timeToShoot;
	private int reloadTime;
	
	public BossEntity(Point2D pos, V2d vel, Dimension2D fieldSize) {
		super(Type.BOSS, pos, vel, DEFAULT_HP_BOSS, 
				new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTION_BOSS, 
								fieldSize.getHeight() * DIMENSION_PROPORTION_BOSS));
		
		this.timeToShoot = TIME_TO_SHOOT;
		this.reloadTime = DEFAULT_RELOAD_TIME;		
	}

	@Override
	public void update(Point2D newPosition) {
		// TODO Auto-generated method stub
		this.setPos(newPosition);
	}

	@Override
	public boolean readyToShoot() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void shoot() {
		// TODO Auto-generated method stub

	}

	@Override
	public int getScore() {
		// TODO Auto-generated method stub
		return 0;
	}

}
