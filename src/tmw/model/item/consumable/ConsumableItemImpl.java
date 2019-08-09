package tmw.model.item.consumable;

import tmw.model.entities.MilkEntity;
import tmw.model.item.AbstractItem;

/**
 * A type of item that, when used, restore a percentage of the character's life.
 * <p>
 * Extension of {@link tmw.model.item.AbstractItem}
 */
public class ConsumableItemImpl extends AbstractItem {

    private final ConsumableItemType type;

    /**
     * @param type The type of the consumable where all his information is contained
     */
    public ConsumableItemImpl(final ConsumableItemType type) {
        super(type.getName(), type.getDescription(), type.getPoints());
        this.type = type;
    }

    /**
     * Method to increase character's life when he uses a consumable.
     * 
     * @param milk The model of the milk character
     */
    @Override
    public void useItem(final MilkEntity milk) {
        this.setMilk(milk);
        this.getMilk().heal((int) Math.round(this.getMilk().getMaxHp() * type.getMultiplier()));
    }
}
