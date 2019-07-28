package tmw.controller;

import java.util.Optional;
import tmw.view.MainView;

public class MainControllerImpl implements MainController {
	
	private final MainView view;
	private Optional<GameControllerImpl> optionalGame = Optional.empty();
	private final AudioController audioController;
	final StageController stageController;
	final MenuControllerImpl menu;
	
	public MainControllerImpl(MainView view) {
		this.view = view;
		audioController = new AudioControllerImpl();
		stageController = new StageControllerImpl(this.view.getStage());
		menu = new MenuControllerImpl(stageController, this);
	}
	
	@Override
	public void init() {
		menu.start();
		
	}
	
	@Override
	public void gotoLevel() {
		
	}

	@Override
	public void gotoMenu() {
		stopGame();
		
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
	public AudioController getAudioController() {
		return this.audioController;
	}

	@Override
	public MainView getView() {
		return this.view;
	}


}
