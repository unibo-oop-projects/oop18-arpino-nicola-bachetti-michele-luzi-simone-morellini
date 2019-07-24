package tmw.model.world;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import tmw.model.GameObject;

/**
 * 
 * @author  Nicola Arpino
 * @version 1.0
 */
public class GameWorldImpl implements GameWorld{
	
	private static int DEFAULTX = 800;
	private static int DEFAULTY = 600;
	private final Rectangle2D worldArea;
	private final Map<GameObject, Point2D> wolrdObjects = new HashMap<GameObject, Point2D>();
	//private final Player player;
	
	public GameWorldImpl(final Rectangle2D area) {
		this.worldArea = area;
	}

	@Override
	public Rectangle2D getWorldArea() {
		return this.worldArea;
	}

	@Override
	public void insertObj(GameObject obj) {
		this.wolrdObjects.put(obj, null);
	}

	@Override
	public void removeObj(GameObject obj) {
		this.wolrdObjects.remove(obj, null);
	}

	@Override
	public Point2D getObjPosition(GameObject obj) {
		return this.wolrdObjects.get(obj);
	}

	@Override
	public List<GameObject> getObjects() {
		List<GameObject> outlist = new ArrayList<GameObject>(wolrdObjects.keySet());
		return Collections.unmodifiableList(outlist);
	}
}
