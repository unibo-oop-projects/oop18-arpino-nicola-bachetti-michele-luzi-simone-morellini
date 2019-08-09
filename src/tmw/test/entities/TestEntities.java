//package tmw.test.entities;
//
//import static org.junit.Assert.assertTrue;
//
//import org.junit.Test;
//
//import javafx.geometry.Dimension2D;
//import tmw.common.P2d;
//import tmw.common.V2d;
//import tmw.model.entities.MilkEntity;
//import tmw.model.entities.MilkEntityImpl;
//
//public class TestEntities {
//	
//	private static final Dimension2D FIELD_DIMENSION = new Dimension2D(1000, 1000);
//	private static final P2d POS = new P2d(250, 0);
//	private static final V2d VEL  = new V2d(0, -1);
//	private static final int FISRT_DAMAGE = 50;
//	private static final int DEFAULT_LIFE = 100;
//	private static final int SECOND_DAMAGE = 110;
//	
//	
//	@Test
//	public void lifeTest() {
//		final MilkEntity milk = new MilkEntityImpl(POS, VEL, FIELD_DIMENSION);
//		for(int i = 0; i < FISRT_DAMAGE; i++ ) {
//			milk.heal(-1);
//		}
//		assertTrue(milk.getLife() == (DEFAULT_LIFE - FISRT_DAMAGE));
//		milk.heal(FISRT_DAMAGE);
//		
//		for(int i = 0; i < FISRT_DAMAGE; i++ ) {
//			milk.heal(-1);
//		}
//		milk.heal(FISRT_DAMAGE);
//		assertTrue(milk.getLife() == DEFAULT_LIFE);
//		
//		for(int i = 0; i < SECOND_DAMAGE; i++ ) {
//			milk.heal(-1);
//		}
//		assertTrue(milk.isAlive() == false);
//		
//	}
//	
//}
