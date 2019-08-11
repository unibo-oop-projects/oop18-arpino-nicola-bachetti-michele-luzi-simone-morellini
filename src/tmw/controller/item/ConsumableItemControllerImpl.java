package tmw.controller.item;

import tmw.common.P2d;
import tmw.controller.world.WorldController;
import tmw.model.item.consumable.ConsumableItemImpl;
import tmw.model.item.consumable.ConsumableItemType;

/**
 * 
 * Class that control consumable Item.
 */
public class ConsumableItemControllerImpl extends AbstractItemController implements ConsumableItemController {

    private final ConsumableItemType type;
    private final ConsumableItemImpl consumableItem;
    private final P2d pos;

    /**
     * Public constructor.
     * 
     * @param pos             position of item
     * @param type            consumable type
     * @param worldController world controller reference
     */
    public ConsumableItemControllerImpl(final P2d pos, final ConsumableItemType type,
            final WorldController worldController) {
        super(worldController);
        this.type = type;
        this.pos = pos;
        this.consumableItem = new ConsumableItemImpl(this.type, this.pos, worldController.getView().getGameRes());
    }

    @Override
    public ConsumableItemType getType() {
        return this.type;
    }

    @Override
    public ConsumableItemImpl getItem() {
        return this.consumableItem;
    }

}
