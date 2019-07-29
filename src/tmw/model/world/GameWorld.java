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
	
	void insertObj(GameEntity obj, Point2D pos);
	
	void removeObj(GameEntity obj, Point2D pos);
	
	Point2D getObjPosition(GameEntity obj);
	
	List<GameEntity> getObjects();
	
	//void createPlayer(Player character);
	
	//player getPlayer();
	
	//enemies getEnemies();

}
