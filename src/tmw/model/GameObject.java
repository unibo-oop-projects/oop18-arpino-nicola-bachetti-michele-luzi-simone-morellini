package tmw.model;


import javafx.geometry.*;
import tmw.common.V2d;

public interface GameObject {
	
	public static enum Type { MILK, STELLE, ABBRACCIO, COOKIE, GOCCIOLE, BULLET, BOSS }
	
	public Type getType();
	
	public void setPos(Point2D position);
	
	//Potrebbe servire un metodo add per le position e altro simile
	
	public void setVel(V2d vel);
	
	public Rectangle2D getBoundary();
	
	public Point2D getCurrentPos();
	
	public V2d getCurrentVel();
}

