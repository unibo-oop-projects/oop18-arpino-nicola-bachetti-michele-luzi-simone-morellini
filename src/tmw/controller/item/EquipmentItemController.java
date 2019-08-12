package tmw.controller.item;

import tmw.model.item.equipment.EquipmentImpl;
import tmw.model.item.equipment.EquipmentType;

/**
 * Interface that control equipment items.
 *
 */
public interface EquipmentItemController {

    /**
     * Getter for equipment type.
     * 
     * @return equipment type
     */
    EquipmentType getType();

    /**
     * Getter for equipment item.
     * 
     * @return equipment item
     */
    EquipmentImpl getItem();
}
