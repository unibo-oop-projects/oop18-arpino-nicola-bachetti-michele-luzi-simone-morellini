package tmw.model.entities;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

public class MilkEntityImpl extends AbstractGameEntity implements MilkEntity{
	
	private final static int DEFAULT_HP_MILK = 100;
	private final static double DIMENSION_PROPORTION = 0.04;

	public MilkEntityImpl(final Point2D pos, final V2d vel, final Dimension2D fieldSize) {
		super(Type.MILK, pos, vel, DEFAULT_HP_MILK, 
				new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTION, 
								fieldSize.getHeight() * DIMENSION_PROPORTION));
		
		// TODO Auto-generated constructor stub
	}

	@Override
	public void shoot() {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public boolean thisIsTheEnd() {
		// TODO Auto-generated method stub
		return this.isAlive();
	}

}
