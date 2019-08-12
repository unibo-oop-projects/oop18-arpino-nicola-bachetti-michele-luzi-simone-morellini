package tmw.controller.item;

import tmw.model.item.Item;

public interface ItemController<K extends Item> {

    K getItem();

}
