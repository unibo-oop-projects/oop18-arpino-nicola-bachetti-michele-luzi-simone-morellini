package tmw.test.item;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.Test;
import tmw.model.inventory.Inventory;
import tmw.model.inventory.InventoryImpl;
import tmw.model.item.*;
import tmw.model.item.consumable.*;
import tmw.model.item.equipment.*;
import tmw.model.item.powerup.*;

/**
 * class to test the operation of the different item and inventory
 * 
 * @author luzzo
 */
public class TestItem {
	
	/**
	 * method to test consumables ConsumableItemType and ConsumableItemImpl
	 */
	@Test
	public void testConsumable() {
		ConsumableItem cons = new ConsumableItemImpl(ConsumableItemType.LACTOSE_FREE_MILK);
		
		assertFalse(cons.isTemporary());
		assertEquals(ConsumableItemType.LACTOSE_FREE_MILK.getDescription(), cons.getDescription());
		assertEquals(ConsumableItemType.LACTOSE_FREE_MILK.getName(), cons.getName());
		assertTrue(cons instanceof Item);
		assertFalse(cons instanceof TemporaryItem);
		assertNotEquals(ConsumableItemType.SKIMMED_MILK.getName(), cons.getName());
	}
	
	/**
	 * method to test EquipmentType and EquipmentImpl
	 */
	@Test
	public void testEquipment() {
		TemporaryItem equip = new EquipmentImpl(EquipmentType.CHOCOLATE);
		
		assertTrue(equip.isTemporary());
		assertEquals(EquipmentType.CHOCOLATE.getName(), equip.getName());
		assertEquals(EquipmentType.CHOCOLATE.getDuration(), equip.getDuration());
		assertTrue(equip instanceof AbstractItem);
		assertTrue(equip instanceof TemporaryItem);
	}
	
	/**
	 * method to test PowerUpType and PowerUpImpl
	 */
	@Test
	public void testPowerUP() {
		TemporaryItem pu = new PowerUpImpl(PowerUpType.SUGAR_CANE);
		
		assertTrue(pu.isTemporary());
		assertTrue(pu instanceof TemporaryItem);
		assertEquals(PowerUpType.SUGAR_CANE.getName(), pu.getName());
		assertTrue(pu instanceof Item);
	}
	
	/**
	 * method to test the features and functions of the inventory
	 */
	@Test
	public void testInventory() {
		Inventory inv = new InventoryImpl();
		
		inv.addItem(new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK));
		inv.removeItem(new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK));
		inv.addItem(new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK));
		assertFalse(inv.isFull());
		inv.addItem(new EquipmentImpl(EquipmentType.CHOCOLATE));
		inv.addItem(new PowerUpImpl(PowerUpType.SUGAR_CANE));
		inv.removeItem(new EquipmentImpl(EquipmentType.CHOCOLATE));
		inv.addItem(new PowerUpImpl(PowerUpType.WHITE_SUGAR));
		inv.addItem(new EquipmentImpl(EquipmentType.COFFEE));
		assertFalse(inv.isFull());
		inv.addItem(new ConsumableItemImpl(ConsumableItemType.LACTOSE_FREE_MILK));
		assertTrue(inv.isFull());
		inv.removeItem(new PowerUpImpl(PowerUpType.WHITE_SUGAR));
		assertFalse(inv.isFull());
		inv.addItem(new EquipmentImpl(EquipmentType.CHOCOLATE));
		assertTrue(inv.isFull());
	}
}
