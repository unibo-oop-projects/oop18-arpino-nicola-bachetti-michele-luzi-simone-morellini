package tmw.controller.entities;

import tmw.model.inventory.Inventory;

public interface MilkController extends EntityController {

    Inventory getInventory();

    int getHp();

}
