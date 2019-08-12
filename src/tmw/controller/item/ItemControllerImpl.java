package tmw.controller.item;

import tmw.controller.world.WorldController;
import tmw.model.item.Item;

public class ItemControllerImpl<K extends Item> extends AbstractItemController implements ItemController<K> {

    private final K item;

    public ItemControllerImpl(final K item, final WorldController worldController) {
        super(worldController);
        this.item = item;
    }

    @Override
    public K getItem() {
        return this.item;
    }

}
