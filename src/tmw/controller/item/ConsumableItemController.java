package tmw.controller.item;

import tmw.model.item.consumable.ConsumableItemImpl;
import tmw.model.item.consumable.ConsumableItemType;

/**
 * Interface that control the consumable items.
 *
 */
public interface ConsumableItemController {

    /**
     * Getter for Consumable Type.
     * 
     * @return consumable type
     */
    ConsumableItemType getType();

    /**
     * Getter for consumable Item.
     * 
     * @return consumable Item.
     */
    ConsumableItemImpl getItem();

}
