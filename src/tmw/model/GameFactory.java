package tmw.model;


import javafx.geometry.Point2D;

import tmw.common.*;


public class GameFactory {
	
	static private GameFactory instance;
	
	static public GameFactory getInstance() {
		if (instance == null) {
			instance = new GameFactory();
		}
		return instance;
	}
	

	public GameObject createMilk(Point2D pos, V2d vel) {
		return new GameObjectImpl(GameObject.Type.MILK, pos, vel);
	}
	
	public GameObject createStelle(Point2D pos, double radius, V2d vel) {
		return new GameObjectImpl(GameObject.Type.STELLE, pos, vel);
	}
	
	public GameObject createBoss(Point2D pos, double radius, V2d vel) {
		return new GameObjectImpl(GameObject.Type.BOSS, pos, vel);

	}
	
	//DA FINIRE CON IL RESTO DELL'ENUM
}
