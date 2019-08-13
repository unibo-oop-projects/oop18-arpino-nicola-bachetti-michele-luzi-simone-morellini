package tmw.controller.entities;

import javafx.geometry.Dimension2D;
import tmw.model.GameEntity;

/**
 * This interface represents the base for any entity controller.
 *
 * @param <T> - the entity class that the controller handle
 */
public interface EntityController<T extends GameEntity> {

    /**
     * This method is called when the window is resized and the entity has to be
     * resized.
     * 
     * @param newDimension - The new dimension of the window that is used to
     *                     calculate the new dimension for the entity
     */
    default void resizeEntity(Dimension2D newDimension) {
        this.getEntity().setDimension(newDimension);
    }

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
    T getEntity();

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
