package tmw.test.item;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.Test;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.entities.MilkEntity;
import tmw.model.entities.MilkEntityImpl;
import tmw.model.inventory.Inventory;
import tmw.model.inventory.InventoryImpl;
import tmw.model.item.Item;
import tmw.model.item.TemporaryItem;
import tmw.model.item.consumable.ConsumableItemImpl;
import tmw.model.item.consumable.ConsumableItemType;
import tmw.model.item.equipment.EquipmentImpl;
import tmw.model.item.equipment.EquipmentType;
import tmw.model.item.powerup.PowerUpType;
import tmw.model.item.powerup.SugarCanePowerUp;
import tmw.model.item.powerup.WhiteSugarPowerUp;

/**
 * Class to test the operation of the different item and inventory.
 */
public class TestItem {

    private static final MilkEntity MILK = new MilkEntityImpl(new P2d(0, 0), new V2d(0, 0), new Dimension2D(0, 0));

    /**
     * method to test {@link ConsumableItemType} and {@link ConsumableItemImpl}.
     */
    @Test
    public void testConsumable() {
        final Item free = new ConsumableItemImpl(ConsumableItemType.LACTOSE_FREE_MILK, MILK);
        final Item skimmed = new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK, MILK);
        final Item whole = new ConsumableItemImpl(ConsumableItemType.WHOLE_MILK, MILK);

        assertFalse(free.isTemporary());
        assertEquals(ConsumableItemType.LACTOSE_FREE_MILK.getDescription(), free.getDescription());
        assertEquals(ConsumableItemType.LACTOSE_FREE_MILK.getName(), free.getName());
        assertNotEquals(ConsumableItemType.SKIMMED_MILK.getName(), free.getName());
        MILK.takeDamage(MILK.getMaxHp() / 2);
        free.useItem();
        MILK.takeDamage(MILK.getMaxHp() / 2);
        skimmed.useItem();
        MILK.takeDamage(MILK.getMaxHp() / 2);
        whole.useItem();
    }

    /**
     * method to test {@link EquipmentType} and {@link EquipmentImpl}.
     */
    @Test
    public void testEquipment() {
        final TemporaryItem chocolate = new EquipmentImpl(EquipmentType.CHOCOLATE, MILK);
        final TemporaryItem coffee = new EquipmentImpl(EquipmentType.COFFEE, MILK);

        assertTrue(chocolate.isTemporary());
        assertEquals(EquipmentType.CHOCOLATE.getName(), chocolate.getName());
        assertEquals(EquipmentType.CHOCOLATE.getDuration(), chocolate.getDuration());
        chocolate.activeEffect();
        chocolate.cancelEffect();
        assertEquals(MILK.getDefaultDamage(), MILK.getDamage());
        coffee.activeEffect();
        coffee.cancelEffect();
        assertEquals(MILK.getDefaultDamage(), MILK.getDamage());
    }

    /**
     * method to test {@link PowerUpType}, {@link SugarCanePowerUp} and
     * {@link WhiteSugarPowerUp}.
     */
    @Test
    public void testPowerUP() {
        final TemporaryItem cane = new SugarCanePowerUp(MILK);
        final TemporaryItem white = new WhiteSugarPowerUp(MILK);

        assertTrue(cane.isTemporary());
        assertEquals(PowerUpType.SUGAR_CANE.getName(), cane.getName());
        cane.activeEffect();
        cane.cancelEffect();
        // assert...
        white.activeEffect();
        white.cancelEffect();
        assertEquals(MILK.getDefaultTimeForReload(), MILK.getTimeForReload());
    }

    /**
     * method to test {@link InventoryImpl} adding and removing item.
     */
    @Test
    public void testInventory() {
        final Inventory inv = new InventoryImpl();

        inv.addItem(new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK, MILK));
        inv.removeItem(0);
        inv.addItem(new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK, MILK));
        assertFalse(inv.isFull());
        inv.addItem(new EquipmentImpl(EquipmentType.CHOCOLATE, MILK));
        inv.addItem(new WhiteSugarPowerUp(MILK));
        inv.removeItem(0);
        inv.addItem(new SugarCanePowerUp(MILK));
        inv.addItem(new EquipmentImpl(EquipmentType.COFFEE, MILK));
        assertFalse(inv.isFull());
        inv.addItem(new ConsumableItemImpl(ConsumableItemType.LACTOSE_FREE_MILK, MILK));
        assertTrue(inv.isFull());
        inv.removeItem(0);
        assertFalse(inv.isFull());
        inv.addItem(new EquipmentImpl(EquipmentType.CHOCOLATE, MILK));
        assertTrue(inv.isFull());
    }
}
