package tmw.model.item;

/**
 * Interface to represent a type of item that, when used, improves a character's feature for a limited period of time.
 * <p>
 * Extension of {@link tmw.model.item.Item} and {@link java.lang.Runnable}
 * 
 * @author luzzo
 */
public interface TemporaryItem extends Item, Runnable{

	/**
	 * Method to set the feature to the character
	 */
	void run();
	
	/**
     * Method to stop the effect
     */
    void stop();

    /**
     * Method to get the duration of the feature (in seconds).
     * @return the duration
     */
    int getDuration();
}
