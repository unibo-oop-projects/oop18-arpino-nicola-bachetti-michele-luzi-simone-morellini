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
	
	public static enum Type { MILK, STELLE, ABBRACCIO, COOKIE, GOCCIOLE, BULLET, BOSS }
	
	public Type getType();
	
	public void setPos(Point2D position);
	
	//Potrebbe servire un metodo add per le position e altro simile
	
	public void setVel(V2d vel);
	
	public void takeDamage(int damage);
	
	public boolean isAlive();
	
	public Rectangle2D getBoundary();
	
	public Point2D getCurrentPos();
	
	public Dimension2D getDimension();
	
	public V2d getCurrentVel();
	
	public boolean intersect(GameEntity entity);

}
