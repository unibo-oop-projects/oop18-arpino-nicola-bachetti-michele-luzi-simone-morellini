package tmw.test.world;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.Test;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import tmw.common.V2d;
import tmw.model.GameObject;
import tmw.model.GameObject.Type;
import tmw.model.GameObjectImpl;
import tmw.model.world.GameWorld;
import tmw.model.world.GameWorldImpl;


public class TestWorld {
	
	@Test
	public void testObjPresence() {
		GameWorld w = new GameWorldImpl(new Rectangle2D(0, 0, 800, 600));
		
		//initially no object should exist
		assertTrue(w.getObjects().isEmpty());
		GameObject obj = new GameObjectImpl(Type.MILK, new Point2D(0, 0), new V2d(0, 0));
		w.insertObj(obj);
		assertTrue(!w.getObjects().isEmpty());
		assertTrue(new Point2D(0, 0).distance(obj.getCurrentPos()) == 0 );
		assertTrue(w.getWorldArea().contains(obj.getCurrentPos()));
		
		//move obj
		//assert that is outside
	}
	
}
