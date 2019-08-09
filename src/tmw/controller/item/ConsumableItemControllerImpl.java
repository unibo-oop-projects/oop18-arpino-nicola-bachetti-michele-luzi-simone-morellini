package tmw.controller.item;

import tmw.common.P2d;
import tmw.model.item.consumable.ConsumableItemImpl;
import tmw.model.item.consumable.ConsumableItemType;
import tmw.view.MainView;

public class ConsumableItemControllerImpl extends AbstractItemController implements ConsumableItemController{

	private final ConsumableItemType type;
	private final ConsumableItemImpl consumableItem;
	private final P2d pos;
	
	/**
	 * Public constructor.
	 * @param type consumable type
	 * @param mainView main view
	 */
	public ConsumableItemControllerImpl(final P2d pos, final ConsumableItemType type, final MainView mainView) {
		super(mainView);
		this.type = type;
		this.pos = pos;
		this.consumableItem = new ConsumableItemImpl(this.type, this.pos, mainView.getGameResolution());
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
