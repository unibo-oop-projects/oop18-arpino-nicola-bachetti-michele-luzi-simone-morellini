package tmw.model;

import javafx.geometry.Dimension2D;
import javafx.geometry.Rectangle2D;
import tmw.common.P2d;
import tmw.common.V2d;

/**
 * This interfeace represents the base for every object in the game that needs to move and
 * has a position in the GameWorld.
 * 
 * @author Michele Bachetti
 * 
 * @version 1.0
 */
public interface GameEntity {
	
	public static enum GameEntityType { MILK, STELLA, ABBRACCIO, COOKIE, GOCCIOLA, BULLET, PLAYER_BULLET, BOSS }
	
	GameEntityType getType();
	
	void setPos(P2d position);
	
	void setVel(V2d vel);
	
	void setSpeed(double newSpeed);
	
	double getSpeed();
	
	void takeDamage(int damage);
	
	boolean isAlive();
	
	Rectangle2D getBoundary();
	
	P2d getCurrentPos();
	
	P2d getCentralPosition();
	
	Dimension2D getDimension();
	
	V2d getCurrentVel();
	
	boolean intersect(GameEntity entity);
	
	void destroy();
	
	void update(P2d newPosition);
	
	void shoot();
	
	boolean readyToShoot();

}
