package tmw.controller.world;

import java.util.Observable;
import java.util.Observer;

import tmw.model.world.GameWorld;

/**
 * This controller manages the world.
 * 
 * @author Nicola Arpino
 * @version 1.0
 */
public class WorldController implements Observer{
	
	
	private GameWorld world;
	
	public WorldController(final GameWorld world) {
		this.world = world;
	}

	@Override
	public void update(Observable o, Object arg) {
		// TODO Auto-generated method stub
	}

}
