package tmw.controller.item;

import tmw.common.P2d;
import tmw.controller.world.WorldController;
import tmw.model.item.powerup.PowerUpType;
import tmw.model.item.powerup.SugarCanePowerUp;

/**
 * 
 * Class that control sugar cane powerUp.
 */
public class SugarCaneControllerImpl extends AbstractItemController implements SugarCaneController {

    private final SugarCanePowerUp sugarCanePowerUp;
    private final P2d pos;

    /**
     * Public constructor.
     * 
     * @param pos             power up position
     * @param worldController world controller reference
     */
    public SugarCaneControllerImpl(final P2d pos, final WorldController worldController) {
        super(worldController);
        this.pos = pos;
        this.sugarCanePowerUp = new SugarCanePowerUp(this.pos, worldController.getView().getGameRes());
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
