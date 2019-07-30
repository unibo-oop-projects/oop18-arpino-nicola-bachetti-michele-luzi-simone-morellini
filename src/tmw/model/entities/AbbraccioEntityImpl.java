package tmw.model.entities;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

public class AbbraccioEntityImpl extends AbstractGameEntity implements AbbraccioEntity {
	
	private final static int DEFAULT_HP_ABBRACCIO = 60;
	private final static double DIMENSION_PROPORTION_ABBRACCIO= 0.04;
	private final static int SCORE = 200; 

	public AbbraccioEntityImpl(Point2D pos, V2d vel, Dimension2D fieldSize) {
		super(Type.ABBRACCIO, pos, vel, DEFAULT_HP_ABBRACCIO, 
				new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTION_ABBRACCIO, 
								fieldSize.getHeight() * DIMENSION_PROPORTION_ABBRACCIO));
	}

	@Override
	public void update(Point2D newPosition) {
		// TODO Auto-generated method stub
		this.setPos(newPosition);
	}

	@Override
	public int getScore() {
		// TODO Auto-generated method stub
		return SCORE;
	}

}
