package tmw.controller.item;

import tmw.model.item.powerup.PowerUpType;
import tmw.model.item.powerup.SugarCanePowerUp;
import tmw.view.MainView;

public class SugarCaneControllerImpl extends AbstractItemController implements SugarCaneController{

	private final SugarCanePowerUp sugarCanePowerUp;
	
	/**
	 * Public constructor.
	 * @param mainView mainView
	 */
	public SugarCaneControllerImpl(final MainView mainView) {
		super(mainView);
		this.sugarCanePowerUp = new SugarCanePowerUp();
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
