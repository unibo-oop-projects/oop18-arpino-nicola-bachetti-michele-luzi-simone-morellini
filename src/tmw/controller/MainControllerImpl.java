package tmw.controller;

import java.util.Optional;
import tmw.common.GameStatesList;
import tmw.model.audio.AudioMaster;
import tmw.model.audio.AudioMasterImpl;
import tmw.view.MainView;

public class MainControllerImpl implements MainController {
	
	private final MainView view;
	private final GameStateSelector selector ;
	private Optional<GameControllerImpl> optionalGame = Optional.empty();
	private static AudioMaster audioMaster;
	
	public MainControllerImpl(MainView view, GameStateSelector selector) {
		this.view = view;
		this.selector = selector;
		audioMaster  = new AudioMasterImpl();
		audioMaster.setVoulme(0.5);
	}

	@Override
	public void gotoLevel() {
		selector.changeScene(GameStatesList.LEVEL);
		
	}

	@Override
	public void gotoMenu() {
		stopGame();
		selector.changeScene(GameStatesList.MAINMENU);
		
	}

	@Override
	public void gotoGameOver() {
		// TODO Auto-generated method stub
		
	}


	private void stopGame() {
		if (optionalGame.isPresent()) {
			optionalGame.get().stopGame();
			optionalGame = Optional.empty();
		}
	}

	@Override
	public void gotoGame() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void gotoNextLevel() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void exit() {
		this.view.exit();
	}

	@Override
	public AudioMaster getAudio() {
		return audioMaster;
	}

}
