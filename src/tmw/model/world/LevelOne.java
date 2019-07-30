package tmw.model.world;

import javafx.beans.InvalidationListener;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.shape.Rectangle;
import tmw.common.V2d;
import tmw.model.GameFactory;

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
	
	
	/**
	 * This method populates the world by adding specific
	 * entities in specific locations. 
	 */
	public void populateWorld() {
		
		this.insertEnemy(GameFactory.getInstance().createDefaultBullet(new Point2D(0, 0), new V2d(0, 0), new Dimension2D(800, 600)));
	}

	@Override
	public void addListener(InvalidationListener listener) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void removeListener(InvalidationListener listener) {
		// TODO Auto-generated method stub
		
	}

}
