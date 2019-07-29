package tmw.model.world;

import java.util.ArrayList;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import tmw.model.GameEntity;

/**
 * 
 * @author  Nicola Arpino
 * @version 1.0
 */
public class GameWorldImpl implements GameWorld{
	
	private static int DEFAULTX = 800;
	private static int DEFAULTY = 600;
	private final Rectangle2D worldArea;
	private final Map<GameEntity, Point2D> wolrdObjects = new HashMap<GameEntity, Point2D>();
	//private final Player player;
	
	public GameWorldImpl(final Rectangle2D area) {
		this.worldArea = area;
	}

	@Override
	public Rectangle2D getWorldArea() {
		return this.worldArea;
	}

	@Override
	public void insertObj(GameEntity obj, Point2D pos) {
		this.wolrdObjects.put(obj, pos);
	}

	@Override
	public void removeObj(GameEntity obj, Point2D pos) {
		this.wolrdObjects.remove(obj, pos);
	}

	@Override
	public Point2D getObjPosition(GameEntity obj) {
		return this.wolrdObjects.get(obj);
	}

	@Override
	public List<GameEntity> getObjects() {
		List<GameEntity> outlist = new ArrayList<GameEntity>(wolrdObjects.keySet());
		return Collections.unmodifiableList(outlist);
	}
}
