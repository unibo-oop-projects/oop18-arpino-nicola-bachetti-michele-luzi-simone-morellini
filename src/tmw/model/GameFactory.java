package tmw.model;

import tmw.common.*;
import tmw.model.*;

public class GameFactory {
	
	static private GameFactory instance;
	
	static public GameFactory getInstance() {
		if (instance == null) {
			instance = new GameFactory();
		}
		return instance;
	}
	
	public GameObject createMilk(P2d pos, double radius, V2d vel) {
		return new GameObject(GameObject.Type.MILK, pos, vel, new CircleHitBox(new P2d(pos.getX(), pos.getY()), radius));
	}
	
	public GameObject createStelle(P2d pos, double radius, V2d vel) {
		return new GameObject(GameObject.Type.STELLE, pos, vel, new CircleHitBox(new P2d(pos.getX(), pos.getY()), radius));
	}
	
	public GameObject createBoss(P2d pos, double radius, V2d vel) {
		return new GameObject(GameObject.Type.BOSS, pos, vel, new CircleHitBox(new P2d(pos.getX(), pos.getY()), radius));
	}
	
	//DA FINIRE CON IL RESTO DELL'ENUM
}
