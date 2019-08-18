package tmw.model.entities;

/**
 * This interface is implemented by the boss of the game.
 *
 */
public interface BossEntity extends Enemy {

    /**
     * This method is called to know if the boss is ready for charging the main
     * character.
     * 
     * @return true if the boss is ready to charge, false otherwise.
     */
    boolean readyToCharge();
    
    /**
     * This method is called to know if the boss is charging the main character.
     * 
     * @return true if the boss is charging, false otherwise
     */
    boolean isCharging();

    /**
     * This method is called when the boss start charging.
     */
    void charge();

    /**
     * This method is called when the boss has to stop charging.
     */
    void stopCharge();
}
