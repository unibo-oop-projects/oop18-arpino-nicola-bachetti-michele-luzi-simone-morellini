package tmw.controller.item;

import tmw.model.item.equipment.EquipmentImpl;
import tmw.model.item.equipment.EquipmentType;
import tmw.view.MainView;

public class EquipmentItemControllerImpl extends AbstractItemController implements EquipmentItemController{

	private final EquipmentType type;
	private final EquipmentImpl equipmentItem;
	
	/**
	 * Public constructor.
	 * @param type equipment type
	 * @param mainView main view
	 */
	public EquipmentItemControllerImpl(final EquipmentType type, final MainView mainView) {
		super(mainView);
		this.type = type;
		this.equipmentItem = new EquipmentImpl(this.type);
		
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
