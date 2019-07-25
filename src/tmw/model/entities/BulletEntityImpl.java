package tmw.model.entities;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

public class BulletEntityImpl extends AbstractGameEntity implements BulletEntity {
	
	private final static int DEFAULT_LIFE_BULLET = 1;
	private final static double DIMENSION_PROPORTIONS_BULLET = 0.003;
	private final static int DEFAULT_DAMAGE = 20;
	
	private final int damage;

	public BulletEntityImpl(final Point2D pos, final V2d vel, final Dimension2D fieldSize, final int damage) {
		super(Type.BULLET, pos, vel, DEFAULT_LIFE_BULLET, 
				new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTIONS_BULLET, 
								fieldSize.getHeight() * DIMENSION_PROPORTIONS_BULLET));
		this.damage = damage;
	}
	
	public BulletEntityImpl(final Point2D pos, final V2d vel, final Dimension2D fieldSize) {
		this(pos, vel, fieldSize, DEFAULT_DAMAGE);
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub

	}

	@Override
	public int getDamage() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void shoot() {
		// TODO Auto-generated method stub

	}

}
