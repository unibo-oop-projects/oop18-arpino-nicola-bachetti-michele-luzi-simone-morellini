package tmw.controller;

import java.util.Optional;

import tmw.common.GameStatesList;
import tmw.view.MainView;

public class MainControllerImpl implements MainController {
	
	private final MainView view;
	private Optional<GameControllerImpl> optionalGame = Optional.empty();
	private final AudioController audioController;
	private final StageController stageController;
	private final MenuControllerImpl menu;
	private AudioSettings audioSettings;
	
	public MainControllerImpl(MainView view) {
		this.view = view;
		this.audioController = new AudioControllerImpl();
		this.stageController = new StageControllerImpl(this.view.getStage());
		this.menu = new MenuControllerImpl(this.stageController, this);
		this.audioSettings = new AudioSettings(this.audioController.getDefaultVolume(), false, false, false);
	}
	
	@Override
	public void init() {
		this.audioController.setVolume(audioSettings.getVolume());
		this.menu.start();		
	}

	@Override
	public void gotoMenu() {
		stopGame();
	}

	private void stopGame() {
		if (optionalGame.isPresent()) {
			optionalGame.get().stopGame();
			optionalGame = Optional.empty();
		}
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

	@Override
	public void setAudioSettings(final AudioSettings settings) {
		this.audioSettings = settings;
	}

	@Override
	public AudioSettings getAdioSettings() {
		return this.audioSettings;
	}

	@Override
	public GameStatesList getLevel() {
		return GameStatesList.LEVELBOSS;
	}
	


}
