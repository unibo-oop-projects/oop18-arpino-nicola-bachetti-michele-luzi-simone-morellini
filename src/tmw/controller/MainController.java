package tmw.controller;

import javafx.geometry.Rectangle2D;
import tmw.controller.audio.AudioController;
import tmw.controller.menu.OptionsSettings;
import tmw.view.MainView;

public interface MainController {
	
	/**
	 * initialize the main menu.
	 */
	void init();
	
	/**
	 * exit the menu.
	 */
	void exit();
	
	/**
	 * Getter for the audio controller.
	 * @return The current AudioController
	 */
	AudioController getAudioController();
	
	/**
	 * Getter for the main view.
	 * @return the MainView
	 */
	MainView getView();
	
	/**
	 * Setter for the option settings.
	 * @param settings OptionSettings
	 */
	void setOptionsSettings(final OptionsSettings settings);
	
	/**
	 * Getter for the option settings.
	 * @return the current option settings
	 */
	OptionsSettings getOptionsSettings();
	
	Rectangle2D getScreenBound();
	
}
