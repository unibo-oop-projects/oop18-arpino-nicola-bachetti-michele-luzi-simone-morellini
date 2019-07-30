package tmw.model.entities;

import javafx.geometry.Point2D;
import tmw.model.GameEntity;

public interface MilkEntity extends GameEntity{

	public boolean thisIsTheEnd();
	
	public void update(final Point2D newPosition, int timeForReload);
	
	public void heal(int amount);
}
