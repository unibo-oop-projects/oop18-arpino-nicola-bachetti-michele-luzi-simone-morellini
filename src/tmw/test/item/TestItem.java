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
	 * method to test {@link ConsumableItemType} and {@link ConsumableItemImpl}
	 */
	@Test
	public void testConsumable() {
		Item free = new ConsumableItemImpl(ConsumableItemType.LACTOSE_FREE_MILK, milk);
		Item skimmed = new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK, milk);
		Item whole = new ConsumableItemImpl(ConsumableItemType.WHOLE_MILK, milk);
		
		assertFalse(free.isTemporary());
		assertEquals(ConsumableItemType.LACTOSE_FREE_MILK.getDescription(), free.getDescription());
		assertEquals(ConsumableItemType.LACTOSE_FREE_MILK.getName(), free.getName());
		assertTrue(free instanceof Item);
		assertFalse(free instanceof TemporaryItem);
		assertNotEquals(ConsumableItemType.SKIMMED_MILK.getName(), free.getName());
		milk.takeDamage(milk.getMaxHp()/2);
		free.useItem();
		milk.takeDamage(milk.getMaxHp()/2);
		skimmed.useItem();
		milk.takeDamage(milk.getMaxHp()/2);
		whole.useItem();
	}
	
	/**
	 * method to test {@link EquipmentType} and {@link EquipmentImpl}
	 */
	@Test
	public void testEquipment() {
		TemporaryItem chocolate = new EquipmentImpl(EquipmentType.CHOCOLATE, milk);
		TemporaryItem coffee = new EquipmentImpl(EquipmentType.COFFEE, milk);
		
		
		assertTrue(chocolate.isTemporary());
		assertEquals(EquipmentType.CHOCOLATE.getName(), chocolate.getName());
		assertEquals(EquipmentType.CHOCOLATE.getDuration(), chocolate.getDuration());
		assertTrue(chocolate instanceof AbstractItem);
		assertTrue(chocolate instanceof TemporaryItem);
		chocolate.activeEffect();
		chocolate.cancelEffect();
		assertEquals(milk.getDefaultDamage(), milk.getDamage());
		coffee.activeEffect();
		coffee.cancelEffect();
		assertEquals(milk.getDefaultDamage(), milk.getDamage());
	}
	
	/**
	 * method to test {@link PowerUpType}, {@link SugarCanePowerUp} and {@link WhiteSugarPowerUp}
	 */
	@Test
	public void testPowerUP() {
		TemporaryItem cane = new SugarCanePowerUp(milk);
		TemporaryItem white = new WhiteSugarPowerUp(milk);
		
		assertTrue(cane.isTemporary());
		assertTrue(cane instanceof TemporaryItem);
		assertEquals(PowerUpType.SUGAR_CANE.getName(), cane.getName());
		assertTrue(cane instanceof Item);
		cane.activeEffect();
		cane.cancelEffect();
		//assert...
		white.activeEffect();
		white.cancelEffect();
		assertEquals(milk.getDefaultTimeForReload(), milk.getTimeForReload());
	}
	
	/**
	 * method to test {@link InventoryImpl} adding and removing item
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
