package tmw.controller.item;

import tmw.common.P2d;
import tmw.model.item.powerup.PowerUpType;
import tmw.model.item.powerup.SugarCanePowerUp;
import tmw.view.MainView;

public class SugarCaneControllerImpl extends AbstractItemController implements SugarCaneController{

	private final SugarCanePowerUp sugarCanePowerUp;
	private final P2d pos;
	
	/**
	 * Public constructor.
	 * @param mainView mainView
	 */
	public SugarCaneControllerImpl(final P2d pos, final MainView mainView) {
		super(mainView);
		this.pos = pos;
		this.sugarCanePowerUp = new SugarCanePowerUp(this.pos, mainView.getGameResolution());
	}

	@Override
	public PowerUpType getType() {
		return PowerUpType.SUGAR_CANE;
	}

	@Override
	public SugarCanePowerUp getItem() {
		return this.sugarCanePowerUp;
	}

}
