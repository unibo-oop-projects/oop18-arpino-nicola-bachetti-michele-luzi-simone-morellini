package tmw.model.entities;

import javafx.geometry.Point2D;
import tmw.model.GameEntity;

public interface BulletEntity extends GameEntity{
	
	void update(final Point2D newPosition);
	
	int getDamage();

}
