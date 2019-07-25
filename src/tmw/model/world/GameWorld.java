package tmw.model.world;

import java.util.List;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import tmw.model.*;

/**
 * Interface for GameWorld. It allows to manage objects
 * 
 * 
 * @author  Nicola Arpino
 * @version 1.0
 */
public interface GameWorld {
	
	Rectangle2D getWorldArea();
	
	void insertObj(GameObject obj);
	
	void removeObj(GameObject obj);
	
	Point2D getObjPosition(GameObject obj);
	
	List<GameObject> getObjects();
	
	//void createPlayer(Player character);
	
	//player getPlayer();
	
	//enemies getEnemies();

}
