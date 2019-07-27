package tmw.model;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;

import tmw.common.*;
import tmw.model.entities.BulletEntityImpl;
import tmw.model.entities.MilkEntityImpl;

public class GameFactory {
	
	static private GameFactory instance;
	
	static public GameFactory getInstance() {
		if (instance == null) {
			instance = new GameFactory();
		}
		return instance;
	}
	

	public GameEntity createMilk(final Point2D pos, final V2d vel, final Dimension2D fieldSize) {
		return new MilkEntityImpl(pos, vel, fieldSize);
	}
	
	public GameEntity createDefaultBullet(final Point2D pos, final V2d vel, final Dimension2D fieldSize) {
		return new BulletEntityImpl(pos, vel, fieldSize);
	}
	
	public GameEntity createPersonalizedBullet(final Point2D pos, final V2d vel, final Dimension2D fieldSize, final int damage) {
		return new  BulletEntityImpl(pos, vel, fieldSize, damage);
	}
	
	
	/*
	public GameEntity createStelle(Point2D pos, double radius, V2d vel) {
		return new AbstractGameEntity(GameEntity.Type.STELLE, pos, vel);
	}
	
	public GameEntity createBoss(Point2D pos, double radius, V2d vel) {
		return new AbstractGameEntity(GameEntity.Type.BOSS, pos, vel);
	}
	*/
	//DA FINIRE CON IL RESTO DELL'ENUM
}
