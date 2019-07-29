package tmw.model;

import javafx.geometry.*;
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
	
	static enum Type { MILK, STELLE, ABBRACCIO, COOKIE, GOCCIOLE, BULLET, BOSS }
	
	Type getType();
	
	void setPos(Point2D position);
	
	void setVel(V2d vel);
	
	void takeDamage(int damage);
	
	boolean isAlive();
	
	Rectangle2D getBoundary();
	
	Point2D getCurrentPos();
	
	Dimension2D getDimension();
	
	V2d getCurrentVel();
	
	boolean intersect(GameEntity entity);
	
	void destroy();
	
	void update(Point2D newPosition);

}
