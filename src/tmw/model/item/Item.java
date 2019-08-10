package tmw.model.item;

import tmw.model.GameObject;
import tmw.model.entities.MilkEntity;

/**
 * Interface to represent the items obtainable in the map. The different
 * existing types, if necessary, will extend this interface.
 */
public interface Item extends GameObject {

    /**
     * @return the name of the item
     */
    String getName();

    /**
     * @return the description of the item
     */
    String getDescription();

    /**
     * @return the points to be added to the score given by the collection of the
     *         item
     */
    int getPoints();

    /**
     * @return whether the item is a TemporaryItem
     */
    boolean isTemporary();

    /**
     * method to use the item.
     * 
     * @param milk The model of the milk character
     */
    void useItem(MilkEntity milk);
}
