package tmw.controller.item;

import tmw.model.item.powerup.PowerUpType;
import tmw.model.item.powerup.WhiteSugarPowerUp;

/**
 * Interface that control white sugar powerUp.
 *
 */
public interface WhiteSugarController {

    /**
     * Getter for powerUp type.
     * 
     * @return powerUp type
     */
    PowerUpType getType();

    /**
     * Getter for whiteSugar powerUp.
     * 
     * @return whiteSugar powerUp
     */
    WhiteSugarPowerUp getItem();

}
