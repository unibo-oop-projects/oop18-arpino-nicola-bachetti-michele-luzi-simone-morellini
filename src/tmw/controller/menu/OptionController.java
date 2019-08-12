package tmw.controller.menu;

/**
 * Interface that controls action related to each button present in the fxml
 * file OptionView.
 *
 */
public interface OptionController {

    /**
     * Set the option scene in the stage.
     */
    void start();

    /**
     * Permits to mute the volume.
     */
    void muteVolume();

    /**
     * Modified the volume based on the player preference.
     */
    void setVolume();

    /**
     * Set the full screen.
     */
    void fullScreen();

    /**
     * Return to the main menu.
     */
    void goBack();

    /**
     * Save the personalize options chose by the player.
     */
    void save();

    /**
     * Set the option settings inherited from the previous scene.
     * 
     * @param settings Option settings
     */
    void resetSettings(OptionsSettings settings);

}
