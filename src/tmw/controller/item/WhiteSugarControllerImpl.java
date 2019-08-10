package tmw.controller.item;

import tmw.common.P2d;
import tmw.controller.world.WorldController;
import tmw.model.item.powerup.PowerUpType;
import tmw.model.item.powerup.WhiteSugarPowerUp;

/**
 * 
 *
 */
public class WhiteSugarControllerImpl extends AbstractItemController implements WhiteSugarController {

    private final WhiteSugarPowerUp whiteSugar;
    private final P2d pos;

    /**
     * Public constructor.
     * 
     * @param pos             power up position
     * @param worldController world controller reference
     */
    public WhiteSugarControllerImpl(final P2d pos, final WorldController worldController) {
        super(worldController.getView().getMainView());
        this.pos = pos;
        this.whiteSugar = new WhiteSugarPowerUp(this.pos, worldController.getView().getGameRes());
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
