package tmw.controller.item;

import tmw.common.P2d;
import tmw.model.item.equipment.EquipmentImpl;
import tmw.model.item.equipment.EquipmentType;
import tmw.view.MainView;

public class EquipmentItemControllerImpl extends AbstractItemController implements EquipmentItemController{

	private final EquipmentType type;
	private final EquipmentImpl equipmentItem;
	private final P2d pos;
	
	/**
	 * Public constructor.
	 * @param type equipment type
	 * @param mainView main view
	 */
	public EquipmentItemControllerImpl(final P2d pos, final EquipmentType type, final MainView mainView) {
		super(mainView);
		this.type = type;
		this.pos = pos;
		this.equipmentItem = new EquipmentImpl(this.type, this.pos, mainView.getGameResolution());
		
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
