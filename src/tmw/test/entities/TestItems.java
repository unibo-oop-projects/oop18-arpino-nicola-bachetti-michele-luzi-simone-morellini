package tmw.test.entities;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.entities.MilkEntity;
import tmw.model.entities.MilkEntityImpl;
import tmw.model.item.consumable.HealingItem;
import tmw.model.item.consumable.HealingItemType;
import tmw.model.item.equipment.Equipment;
import tmw.model.item.equipment.EquipmentType;
import tmw.model.item.powerup.SugarCanePowerUp;
import tmw.model.item.powerup.WhiteSugarPowerUp;

public class TestItems {

    private static final Dimension2D FIELD_DIMENSION = new Dimension2D(1000, 1000);
    private static final P2d POS = new P2d(250, 0);
    private static final V2d VEL = new V2d(0, -1);
    private MilkEntity milk = new MilkEntityImpl(POS, VEL, FIELD_DIMENSION);
    private static final P2d LACTOSE_FREE_POSITION = new P2d(600, 400);
    private static final P2d SKIMMED_POSITION = new P2d(300, 200);
    private static final P2d WHOLE_POSITION = new P2d(400, 200);
    private static final P2d CHOCOLATE_POSITION = new P2d(150, 200);
    private static final P2d COFFEE_POSITION = new P2d(350, 100);
    private static final P2d SUGAR_POSITION = new P2d(350, 500);
    private static final P2d SUGAR_CANE_POSITION = new P2d(150, 300);
    private static final int FIRST_TEST_DAMAGE = 99;

    private HealingItem skimmed = new HealingItem(HealingItemType.SKIMMED_MILK, SKIMMED_POSITION, FIELD_DIMENSION);
    private HealingItem lactose = new HealingItem(HealingItemType.LACTOSE_FREE_MILK, LACTOSE_FREE_POSITION,
            FIELD_DIMENSION);
    private HealingItem whole = new HealingItem(HealingItemType.WHOLE_MILK, WHOLE_POSITION, FIELD_DIMENSION);
    private Equipment chocolate = new Equipment(EquipmentType.CHOCOLATE, CHOCOLATE_POSITION, FIELD_DIMENSION);
    private Equipment coffe = new Equipment(EquipmentType.COFFEE, COFFEE_POSITION, FIELD_DIMENSION);
    private WhiteSugarPowerUp sugar = new WhiteSugarPowerUp(SUGAR_POSITION, FIELD_DIMENSION);
    private SugarCanePowerUp sugarCane = new SugarCanePowerUp(SUGAR_CANE_POSITION, FIELD_DIMENSION);

    @Test
    public void testHealing() {
        milk.heal(FIRST_TEST_DAMAGE);
        final int prevLife = milk.getCurrentHealth();
        skimmed.useItem(milk);
        System.out.println(prevLife);
        assertTrue(
                milk.getCurrentHealth() == prevLife + (HealingItemType.SKIMMED_MILK.getMultiplier() * milk.getMaxHp()));
    }

}
