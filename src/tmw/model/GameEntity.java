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
public interface GameEntity extends GameObject {
	
	public static enum GameEntityType { MILK, STELLA, ABBRACCIO, COOKIE, GOCCIOLA, BULLET, PLAYER_BULLET, BOSS }
	
	GameEntityType getType();
	
	void setVel(V2d vel);
	
	void setSpeed(double newSpeed);
	
	double getSpeed();
	
	void takeDamage(int damage);
	
	boolean isAlive();
	
	V2d getCurrentVel();
	
	void destroy();
	
	void update(P2d newPosition);
	
	void shoot();
	
	boolean readyToShoot();

}
