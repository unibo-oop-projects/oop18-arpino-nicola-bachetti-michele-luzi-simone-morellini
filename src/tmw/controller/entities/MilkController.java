package tmw.controller.entities;

import tmw.model.entities.MilkEntity;
import tmw.model.inventory.Inventory;

public interface MilkController extends EntityController<MilkEntity> {

    Inventory getInventory();

    int getHp();
}
