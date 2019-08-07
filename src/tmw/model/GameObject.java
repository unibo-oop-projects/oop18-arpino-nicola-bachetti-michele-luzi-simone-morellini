package tmw.model;

import javafx.geometry.Dimension2D;
import javafx.geometry.Rectangle2D;
import tmw.common.P2d;

public interface GameObject {
	
	void setPos(P2d position);
	
	Rectangle2D getBoundary();
	
	P2d getCurrentPos();
	
	P2d getCentralPosition();
	
	Dimension2D getDimension();
	
	boolean intersect(GameObject object);

}
