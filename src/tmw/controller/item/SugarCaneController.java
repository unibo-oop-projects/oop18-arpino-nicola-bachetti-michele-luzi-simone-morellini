package tmw.controller.item;

import tmw.model.item.powerup.PowerUpType;
import tmw.model.item.powerup.SugarCanePowerUp;

/**
 * Interface that control sugar Cane powerUp.
 *
 */
public interface SugarCaneController {

    /**
     * Getter for the sugarCane type.
     * 
     * @return sugarCane type
     */
    PowerUpType getType();

    /**
     * Getter for the sugarCane Item.
     * 
     * @return sugarCane powerUp
     */
    SugarCanePowerUp getItem();

}
