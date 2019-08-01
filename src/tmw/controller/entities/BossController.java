package tmw.controller.entities;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import tmw.common.V2d;
import tmw.model.GameEntity;
import tmw.model.entities.BossEntity;
import tmw.model.entities.BossEntityImpl;

public class BossController implements EntityController {
	
	private final BossEntity boss;
	//private final World world;
	
	public BossController(final Point2D pos, final Dimension2D fieldSize) {
		this.boss = new BossEntityImpl(pos, new V2d(0, 0), fieldSize);
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void draw() {
		//Scrivere il codice quando so come disegnare nel mondo
	}

	@Override
	public GameEntity getEntity() {
		// TODO Auto-generated method stub
		return this.boss;
	}

	@Override
	public void delete() {
		// TODO Auto-generated method stub
		
	}

}
