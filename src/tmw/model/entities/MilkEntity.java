package tmw.model.entities;

import javafx.geometry.Point2D;

public interface MilkEntity {

	public boolean thisIsTheEnd();
	
	public void update(final Point2D newPosition, int timeForReload);
	
	public void heal(int amount);
	
	public void shoot();
}
