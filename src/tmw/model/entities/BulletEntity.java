package tmw.model.entities;

import javafx.geometry.Point2D;

public interface BulletEntity {
	
	void update(final Point2D newPosition);
	
	int getDamage();

}
