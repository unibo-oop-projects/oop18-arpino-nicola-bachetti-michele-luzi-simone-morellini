package tmw.controller.entities;

import tmw.model.inventory.Inventory;

public interface MilkController extends EntityController {

    Inventory getInventory();

    int getHp();

    /**
     * Getter for player max hp.
     * 
     * @return max hp
     */
    int getMaxHp();
}
