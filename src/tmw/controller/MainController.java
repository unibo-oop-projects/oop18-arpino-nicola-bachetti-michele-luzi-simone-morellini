package tmw.controller;

import tmw.common.GameStatesList;
import tmw.view.MainView;

public interface MainController {
	
	void init();

//	void gotoLevel();
//	
	void gotoMenu();
//	
//	void gotoGameOver();
//	
//	void gotoGame();
//	
//	void gotoNextLevel();
	
	void exit();
	
	AudioController getAudioController();
	
	MainView getView();
	
	void setAudioSettings(final AudioSettings settings);
	
	AudioSettings getAdioSettings();
	
	GameStatesList getLevel();
	
}
