package tmw.controller.item;

import tmw.model.item.Item;
import tmw.view.MainView;

/**
 * Abstract controller for items.
 *
 */
public abstract class AbstractItemController {

    private final MainView mainView;

    /**
     * Public constructor.
     * 
     * @param mainView main view
     */
    public AbstractItemController(final MainView mainView) {
        this.mainView = mainView;
    }

    /**
     * draw the item
     */
    public void draw() {
        this.mainView.render(this);
    }

    /**
     * 
     * @return
     */
    public abstract Item getItem();
}
