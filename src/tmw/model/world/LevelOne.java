package tmw.model.world;

import java.util.Map;

import javafx.beans.InvalidationListener;
import javafx.geometry.Point2D;
import javafx.scene.shape.Rectangle;
import tmw.controller.entities.EntityController;

/**
 * This class represents the first Level of the game.
 * 
 * @author Nicola Arpino
 * @version 1.0
 *
 */
public class LevelOne extends AbstractWorld{

	public LevelOne(Rectangle area) {
		super(area);
	}
	

	@Override
	public void addListener(InvalidationListener listener) {
		
	}

	@Override
	public void removeListener(InvalidationListener listener) {

	}

}
