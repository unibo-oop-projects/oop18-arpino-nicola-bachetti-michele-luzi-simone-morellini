package tmw.controller.item;

import tmw.model.item.consumable.ConsumableItemImpl;
import tmw.model.item.consumable.ConsumableItemType;
import tmw.view.MainView;

public class ConsumableItemControllerImpl extends AbstractItemController implements ConsumableItemController{

	private final ConsumableItemType type;
	private final ConsumableItemImpl consumableItem;
	
	/**
	 * Public constructor.
	 * @param type consumable type
	 * @param mainView main view
	 */
	public ConsumableItemControllerImpl(final ConsumableItemType type, final MainView mainView) {
		super(mainView);
		this.type = type;
		this.consumableItem = new ConsumableItemImpl(this.type);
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
