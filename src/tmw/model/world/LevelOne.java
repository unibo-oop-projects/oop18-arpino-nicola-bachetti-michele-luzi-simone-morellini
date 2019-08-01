package tmw.model.world;

import javafx.beans.InvalidationListener;
import javafx.scene.shape.Rectangle;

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
		this.populateWorld();
	}
	

	@Override
	public void addListener(InvalidationListener listener) {
		
	}

	@Override
	public void removeListener(InvalidationListener listener) {

	}


	@Override
	public void populateWorld() {
		
		//TODO
	}
}
