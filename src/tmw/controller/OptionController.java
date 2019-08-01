package tmw.controller;

/**
 * Interface that controls action related to each button present in the fxml file OptionView
 * @author Alessandra
 *
 */
public interface OptionController {
	
	
	/**
	 * method that set the option scene in the stage
	 */
	void start();
	
	/**
	 * muteVolume permits to mute the volume 
	 */
	void muteVolume();
	
	/**
	 * setVolume modified the volume based on the player preference 
	 */
	void setVolume();
	
	/**
	 * set the full screen
	 */
	void fullScreen();
	
	/**
	 * return to the main menu
	 */
	void goBack();
	
	/**
	 * save the personalize options chose by the player
	 */
	void save();
	
	void resetSettings(final OptionsSettings settings);
	

}
