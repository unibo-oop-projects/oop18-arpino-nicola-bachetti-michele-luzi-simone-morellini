package tmw.controller.item;

import tmw.common.P2d;
import tmw.model.item.powerup.PowerUpType;
import tmw.model.item.powerup.WhiteSugarPowerUp;
import tmw.view.MainView;

public class WhiteSugarControllerImpl extends AbstractItemController implements WhiteSugarController{

	private final WhiteSugarPowerUp whiteSugar;
	private final P2d pos;
	
	/**
	 * Public constructor.
	 * @param mainView main view
	 */
	public WhiteSugarControllerImpl(final P2d pos, MainView mainView) {
		super(mainView);
		this.pos = pos;
		this.whiteSugar = new WhiteSugarPowerUp(this.pos, mainView.getGameResolution());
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
