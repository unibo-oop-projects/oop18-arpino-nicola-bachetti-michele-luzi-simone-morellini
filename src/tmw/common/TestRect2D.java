package tmw.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class TestRect2D {

    Rec2D rec = new Rec2D(new P2d(100, 100), new P2d(200, 50));
    Rec2D rec2 = new Rec2D(new P2d(300, 200), new P2d(400, 150));
    Rec2D rec3 = new Rec2D(new P2d(0, 0), new P2d(500, 500));
    Rec2D rec4 = new Rec2D(new P2d(100, 100), 100, 50);
    
    @Test
    public void string() {
        System.out.println(rec.toString());
        System.out.println(rec4.toString());
        System.out.println(rec2.toString());
        System.out.println(rec3.toString());
    }

    @Test
    public void testIsIn() {
        Rec2D rec = new Rec2D(new P2d(100, 100), new P2d(200, 50));
        P2d point = new P2d(150, 75);
        assertTrue(rec.isIn(point));
        assertFalse(rec.isIn(new P2d(300, 100)));
        assertTrue(rec.isIn(new P2d(100, 100)));
        assertFalse(rec.isIn(new P2d(200, 20)));
    }

    @Test
    public void testIntersect() {
        Rec2D rec = new Rec2D(new P2d(100, 100), new P2d(200, 50));
        assertTrue(rec.intersects(new Rec2D(new P2d(50, 150), new P2d(150, 75))));
        assertFalse(rec.intersects(new Rec2D(new P2d(300, 100), new P2d(400, 50))));
    }

    @Test
    public void testGeneric() {
        assertEquals(rec.getWidth(), rec2.getWidth(), 0);
        assertEquals(rec.getHeight(), rec2.getHeight(), 0);
        assertNotEquals(rec.getWidth(), rec3.getWidth(), 0);
        assertNotEquals(rec.getHeight(), rec3.getHeight(), 0);
        assertEquals(rec, rec4);
    }

}
