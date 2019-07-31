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
	
	
	/**
	 * This method populates the world by adding specific
	 * entities in specific locations. 
	 */
	public void populateWorld() {
		
		//TODO
		//Many insert methods called on world
		//TODO
	}

	@Override
	public void addListener(InvalidationListener listener) {
		
	}

	@Override
	public void removeListener(InvalidationListener listener) {

	}
}
