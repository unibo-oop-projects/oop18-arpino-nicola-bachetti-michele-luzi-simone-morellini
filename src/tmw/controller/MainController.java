package tmw.controller;

import tmw.model.audio.AudioMaster;


public interface MainController {

	void gotoLevel();
	
	void gotoMenu();
	
	void gotoGameOver();
	
	void gotoGame();
	
	void gotoNextLevel();
	
	void exit();
	
	AudioMaster getAudio();
	
	
	

}
