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
	private OptionsSettings optionsSettings;
	
	public MainControllerImpl(MainView view) {
		this.view = view;
		this.audioController = new AudioControllerImpl();
		this.stageController = new StageControllerImpl(this.view.getStage());
		this.menu = new MenuControllerImpl(this.stageController, this);
		this.optionsSettings = new OptionsSettings(this.audioController.getDefaultVolume(), false, false, false);
	}
	
	@Override
	public void init() {
		this.audioController.setVolume(optionsSettings.getVolume());
		this.menu.start();		
	}

	@Override
	public void gotoMenu() {
		stopGame();
	}

	private void stopGame() {
		if (optionalGame.isPresent()) {
			optionalGame.get().stop();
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
	public void setOptionsSettings(final OptionsSettings settings) {
		this.optionsSettings = settings;
	}

	@Override
	public OptionsSettings getOptionsSettings() {
		return this.optionsSettings;
	}

	@Override
	public GameStatesList getLevel() {
		return GameStatesList.LEVELBOSS;
	}

	


}
