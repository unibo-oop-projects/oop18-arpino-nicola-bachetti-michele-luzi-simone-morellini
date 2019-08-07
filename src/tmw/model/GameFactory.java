package tmw.model;

import javafx.geometry.Dimension2D;

import tmw.common.*;
import tmw.model.GameEntity.GameEntityType;
import tmw.model.entities.BulletEntity;
import tmw.model.entities.BulletEntityImpl;
import tmw.model.entities.MilkEntity;
import tmw.model.entities.MilkEntityImpl;

public class GameFactory {
	
	static private GameFactory instance;
	
	static public GameFactory getInstance() {
		if (instance == null) {
			instance = new GameFactory();
		}
		return instance;
	}
	

	public MilkEntity createMilk(final P2d pos, final V2d vel, final Dimension2D fieldSize) {
		return new MilkEntityImpl(pos, vel, fieldSize);
	}
	
	public BulletEntity createDefaultBullet(final P2d pos, final V2d vel, final Dimension2D fieldSize) {
		return new BulletEntityImpl(pos, vel, fieldSize);
	}
	

	public GameEntity createPersonalizedBullet(final GameEntityType type,final P2d pos, final V2d vel, final Dimension2D fieldSize, final int damage) {
		return new BulletEntityImpl(type, pos, vel, fieldSize, damage);
	}
	
	/*
	public GameEntity createStelle(Point2D pos, double radius, V2d vel) {
		return new 
	}
	
	/*
	public GameEntity createBoss(Point2D pos, double radius, V2d vel) {
		return new AbstractGameEntity(GameEntity.Type.BOSS, pos, vel);
	}
	*/
	//DA FINIRE CON IL RESTO DELL'ENUM
}
