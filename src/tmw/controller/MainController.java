package tmw.controller;

public interface MainController {
	
	void init();

	void gotoLevel();
	
	void gotoMenu();
	
	void gotoGameOver();
	
	void gotoGame();
	
	void gotoNextLevel();
	
	void exit();
	
	AudioController getAudioController();
	
}
