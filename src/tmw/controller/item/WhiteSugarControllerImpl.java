package tmw.controller.item;

import tmw.model.item.powerup.PowerUpType;
import tmw.model.item.powerup.WhiteSugarPowerUp;
import tmw.view.MainView;

public class WhiteSugarControllerImpl extends AbstractItemController implements WhiteSugarController{

	private final WhiteSugarPowerUp whiteSugar;
	
	/**
	 * Public constructor.
	 * @param mainView main view
	 */
	public WhiteSugarControllerImpl(MainView mainView) {
		super(mainView);
		this.whiteSugar = new WhiteSugarPowerUp();
	}

	@Override
	public PowerUpType getType() {
		return PowerUpType.WHITE_SUGAR;
	}

	@Override
	public WhiteSugarPowerUp getItem() {
		return this.whiteSugar;
	}

}
