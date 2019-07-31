package tmw.model.item;

/**
 * Interface to represent the items obtainable in the map.
 * The different existing types, if necessary, will extend this interface.
 * 
 * @author luzzo
 */
public interface Item {

	/**
     * @return the name of the item
     */
    String getName();
    
    /**
     * @return the description of the item
     */
    String getDescription();

    /**
     * @return the points to be added to the score given by the collection of the item
     */
    int getPoints();
    
    /**
     * @return whether the item is a TemporaryItem
     */
    boolean isTemporary();
    
    /**
     * method to use the item
     */
    void useItem();
}
