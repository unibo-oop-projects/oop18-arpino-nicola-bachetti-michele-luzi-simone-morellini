package tmw.controller.entities;

import tmw.model.GameEntity;

/**
 * This interface represents the base for any entity controller.
 *
 */

public interface EntityController {

    /**
     * This method is called to update the entity controlled by the controller.
     * 
     * @param dt - The time passed from the last update
     */
    void update(double dt);

    /**
     * This method is called when the entity has to be draw on the screen.
     */
    void draw();

    /**
     * This method is called to get the {@link GameEntity} controlled by the
     * controller.
     * 
     * @return the entity controlled by the controller
     */
    GameEntity getEntity();

    /**
     * This method is called when the entity has to be removed from the game.
     */
    void delete();

//    /**
//     * This method is used to check if the entity handled by the controller
//     * intersect with other objects in the game.
//     * 
//     * @return true if the entity is intersecting with another object, false
//     *         otherwise
//     */
//    boolean checkIntersect();
}
