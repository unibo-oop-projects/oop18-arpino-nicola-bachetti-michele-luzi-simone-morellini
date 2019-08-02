package tmw.test.item;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.Test;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.entities.MilkEntity;
import tmw.model.entities.MilkEntityImpl;
import tmw.model.inventory.Inventory;
import tmw.model.inventory.InventoryImpl;
import tmw.model.item.*;
import tmw.model.item.consumable.*;
import tmw.model.item.equipment.*;
import tmw.model.item.powerup.*;

/**
 * Class to test the operation of the different item and inventory
 * 
 * @author luzzo
 */
public class TestItem {
	
	private final static MilkEntity milk = new MilkEntityImpl(new P2d(0, 0), new V2d(0, 0), new Dimension2D(0, 0));
	
	/**
	 * method to test consumables ConsumableItemType and ConsumableItemImpl
	 */
	@Test
	public void testConsumable() {
		Item cons1 = new ConsumableItemImpl(ConsumableItemType.LACTOSE_FREE_MILK, milk);
		Item cons2 = new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK, milk);
		Item cons3 = new ConsumableItemImpl(ConsumableItemType.WHOLE_MILK, milk);
		
		assertFalse(cons1.isTemporary());
		assertEquals(ConsumableItemType.LACTOSE_FREE_MILK.getDescription(), cons1.getDescription());
		assertEquals(ConsumableItemType.LACTOSE_FREE_MILK.getName(), cons1.getName());
		assertTrue(cons1 instanceof Item);
		assertFalse(cons1 instanceof TemporaryItem);
		assertNotEquals(ConsumableItemType.SKIMMED_MILK.getName(), cons1.getName());
		milk.takeDamage(milk.getMaxHp()/2);
		cons1.useItem();
		milk.takeDamage(milk.getMaxHp()/2);
		cons2.useItem();
		milk.takeDamage(milk.getMaxHp()/2);
		cons3.useItem();
	}
	
	/**
	 * method to test EquipmentType and EquipmentImpl
	 */
	@Test
	public void testEquipment() {
		TemporaryItem equip1 = new EquipmentImpl(EquipmentType.CHOCOLATE, milk);
		TemporaryItem equip2 = new EquipmentImpl(EquipmentType.COFFEE, milk);
		
		
		assertTrue(equip1.isTemporary());
		assertEquals(EquipmentType.CHOCOLATE.getName(), equip1.getName());
		assertEquals(EquipmentType.CHOCOLATE.getDuration(), equip1.getDuration());
		assertTrue(equip1 instanceof AbstractItem);
		assertTrue(equip1 instanceof TemporaryItem);
		equip1.run();
		equip1.stop();
		assertEquals(milk.getDefaultDamage(), milk.getDamage());
		equip2.run();
		equip2.stop();
		assertEquals(milk.getDefaultDamage(), milk.getDamage());
	}
	
	/**
	 * method to test PowerUpType and PowerUpImpl
	 */
	@Test
	public void testPowerUP() {
		TemporaryItem pu1 = new SugarCanePowerUp(milk);
		TemporaryItem pu2 = new WhiteSugarPowerUp(milk);
		
		assertTrue(pu1.isTemporary());
		assertTrue(pu1 instanceof TemporaryItem);
		assertEquals(PowerUpType.SUGAR_CANE.getName(), pu1.getName());
		assertTrue(pu1 instanceof Item);
		pu1.run();
		pu1.stop();
		//assert...
		pu2.run();
		pu2.stop();
		assertEquals(milk.getDefaultTimeForReload(), milk.getTimeForReload());
	}
	
	/**
	 * method to test the features and functions of the inventory
	 */
	@Test
	public void testInventory() {
		Inventory inv = new InventoryImpl();
		
		inv.addItem(new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK, milk));
		inv.removeItem(0);
		inv.addItem(new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK, milk));
		assertFalse(inv.isFull());
		inv.addItem(new EquipmentImpl(EquipmentType.CHOCOLATE, milk));
		inv.addItem(new WhiteSugarPowerUp(milk));
		inv.removeItem(0);
		inv.addItem(new SugarCanePowerUp(milk));
		inv.addItem(new EquipmentImpl(EquipmentType.COFFEE, milk));
		assertFalse(inv.isFull());
		inv.addItem(new ConsumableItemImpl(ConsumableItemType.LACTOSE_FREE_MILK, milk));
		assertTrue(inv.isFull());
		inv.removeItem(0);
		assertFalse(inv.isFull());
		inv.addItem(new EquipmentImpl(EquipmentType.CHOCOLATE, milk));
		assertTrue(inv.isFull());
	}
}
