package tmw.controller.item;

import tmw.common.P2d;
import tmw.controller.world.WorldController;
import tmw.model.item.equipment.EquipmentImpl;
import tmw.model.item.equipment.EquipmentType;

/**
 * Class that control Equipment Item.
 *
 */
public class EquipmentItemControllerImpl extends AbstractItemController implements EquipmentItemController {

    private final EquipmentType type;
    private final EquipmentImpl equipmentItem;
    private final P2d pos;

    /**
     * 
     * @param pos             position
     * @param type            type
     * @param worldController world controller
     */
    public EquipmentItemControllerImpl(final P2d pos, final EquipmentType type, final WorldController worldController) {
        super(worldController);
        this.type = type;
        this.pos = pos;
        this.equipmentItem = new EquipmentImpl(this.type, this.pos, worldController.getView().getGameRes());

    }

    @Override
    public EquipmentType getType() {
        return this.type;
    }

    @Override
    public EquipmentImpl getItem() {
        return this.equipmentItem;
    }

}
