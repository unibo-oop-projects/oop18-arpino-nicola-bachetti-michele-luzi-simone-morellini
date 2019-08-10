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
    private static final P2d P = new P2d(0, 0);
    private static final Dimension2D D = new Dimension2D(0, 0);

    /**
     * method to test {@link ConsumableItemType} and {@link ConsumableItemImpl}.
     */
    @Test
    public void testConsumable() {
        final Item free = new ConsumableItemImpl(ConsumableItemType.LACTOSE_FREE_MILK, P, D);
        final Item skimmed = new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK, P, D);
        final Item whole = new ConsumableItemImpl(ConsumableItemType.WHOLE_MILK, P, D);

        assertFalse(free.isTemporary());
        assertEquals(ConsumableItemType.LACTOSE_FREE_MILK.getDescription(), free.getDescription());
        assertEquals(ConsumableItemType.LACTOSE_FREE_MILK.getName(), free.getName());
        assertNotEquals(ConsumableItemType.SKIMMED_MILK.getName(), free.getName());
        MILK.takeDamage(MILK.getMaxHp() / 2);
        free.useItem(MILK);
        assertNotEquals(MILK.getMaxHp(), MILK.getCurrentHealth());
        MILK.takeDamage(MILK.getMaxHp() / 2);
        skimmed.useItem(MILK);
        assertNotEquals(MILK.getMaxHp(), MILK.getCurrentHealth());
        MILK.takeDamage(MILK.getMaxHp() / 2);
        whole.useItem(MILK);
        assertEquals(MILK.getMaxHp(), MILK.getCurrentHealth());
    }

    /**
     * method to test {@link EquipmentType} and {@link EquipmentImpl}.
     */
    @Test
    public void testEquipment() {
        final TemporaryItem chocolate = new EquipmentImpl(EquipmentType.CHOCOLATE, P, D);
        final TemporaryItem coffee = new EquipmentImpl(EquipmentType.COFFEE, P, D);

        assertTrue(chocolate.isTemporary());
        assertEquals(EquipmentType.CHOCOLATE.getName(), chocolate.getName());
        assertEquals(EquipmentType.CHOCOLATE.getDuration(), chocolate.getDuration());
        chocolate.useItem(MILK);
        assertNotEquals(MILK.getDefaultDamage(), MILK.getDamage());
        coffee.useItem(MILK);
        assertNotEquals(MILK.getDefaultDamage(), MILK.getDamage());
    }

    /**
     * method to test {@link PowerUpType}, {@link SugarCanePowerUp} and
     * {@link WhiteSugarPowerUp}.
     */
    @Test
    public void testPowerUP() {
        final TemporaryItem cane = new SugarCanePowerUp(P, D);
        final TemporaryItem white = new WhiteSugarPowerUp(P, D);

        assertTrue(cane.isTemporary());
        assertEquals(PowerUpType.SUGAR_CANE.getName(), cane.getName());
        cane.useItem(MILK);
        assertNotEquals(MILK.getDefaultSpeed(), MILK.getSpeed());
        white.useItem(MILK);
        assertNotEquals(MILK.getDefaultTimeForReload(), MILK.getTimeForReload());
    }

    /**
     * method to test {@link InventoryImpl} adding and removing item.
     */
    @Test
    public void testInventory() {
        final Inventory inv = new InventoryImpl();

        inv.addItem(new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK, P, D));
        inv.removeItem(0);
        inv.addItem(new ConsumableItemImpl(ConsumableItemType.SKIMMED_MILK, P, D));
        assertFalse(inv.isFull());
        inv.addItem(new EquipmentImpl(EquipmentType.CHOCOLATE, P, D));
        inv.addItem(new WhiteSugarPowerUp(P, D));
        inv.removeItem(0);
        inv.addItem(new SugarCanePowerUp(P, D));
        inv.addItem(new EquipmentImpl(EquipmentType.COFFEE, P, D));
        assertFalse(inv.isFull());
        inv.addItem(new ConsumableItemImpl(ConsumableItemType.LACTOSE_FREE_MILK, P, D));
        assertTrue(inv.isFull());
        inv.removeItem(0);
        assertFalse(inv.isFull());
        inv.addItem(new EquipmentImpl(EquipmentType.CHOCOLATE, P, D));
        assertTrue(inv.isFull());
    }
}
