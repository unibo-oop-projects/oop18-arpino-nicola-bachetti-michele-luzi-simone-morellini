package tmw.controller;

/**
 * Interface that controls action related to each button present in the fxml file MenuView
 * @author Alessandra
 *
 */
public interface MenuController {
	
	/**
	 * method that set the menu scene in the stage
	 */
	void start();
	
	/**
	 * method linked to the play button,
	 * permit to chose one of the game level
	 */
	void toLevelMenu();
	
	/**
	 * method connected to the option button,
	 * permit to access the options screen
	 */
	void toOption();
	
	/**
	 * method linked to the button exit that permit to leave the game
	 */
	void quit();

}
