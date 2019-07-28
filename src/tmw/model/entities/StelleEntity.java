package tmw.model.entities;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

public class StelleEntity extends AbstractGameEntity implements Enemy, MovingEntity, ShooterEntity {
	
	private final static int DEFAULT_HP_STELLE = 40;
	private final static int TIME_TO_SHOOT = 60;
	private final static double DIMENSION_PROPORTION_STELLE= 0.04;
	private final static int SCORE = 20; 
	
	private int timeToShoot = TIME_TO_SHOOT;

	public StelleEntity(Point2D pos, V2d vel, Dimension2D fieldSize) {
		super(Type.STELLE, pos, vel, DEFAULT_HP_STELLE, 
				new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTION_STELLE, 
								fieldSize.getHeight() * DIMENSION_PROPORTION_STELLE));
		// TODO Auto-generated constructor stub
	}

	@Override
	public void update(Point2D newPosition) {
		// TODO Auto-generated method stub
		this.setPos(newPosition);
		this.timeToShoot--;
	}

	@Override
	public void shoot() {
		// TODO Auto-generated method stub
		if(this.readyToShoot()) {
			this.timeToShoot = TIME_TO_SHOOT;
		}
	}
	
	@Override
	public boolean readyToShoot() {
		return this.timeToShoot < 0;
	}

	@Override
	public int getScore() {
		// TODO Auto-generated method stub
		return SCORE;
	}

}
