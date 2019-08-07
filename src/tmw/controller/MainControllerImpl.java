package tmw.controller;

import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import tmw.controller.audio.AudioController;
import tmw.controller.audio.AudioControllerImpl;
import tmw.controller.menu.MenuControllerImpl;
import tmw.controller.menu.OptionsSettings;
import tmw.controller.menu.StageController;
import tmw.controller.menu.StageControllerImpl;
import tmw.view.MainView;

public class MainControllerImpl implements MainController {
	
	private final MainView mainView;
	private final AudioController audioController;
	private final StageController stageController;
	private final MenuControllerImpl menu;
	private OptionsSettings optionsSettings;
	private Rectangle2D screenBound = Screen.getPrimary().getVisualBounds();
	
	/**
	 * Public constructor
	 * @param view
	 */
	public MainControllerImpl(MainView view) {
		this.mainView = view;
		this.audioController = new AudioControllerImpl();
		this.stageController = new StageControllerImpl(this.mainView.getStage());
		this.menu = new MenuControllerImpl(this.stageController, this);
		this.optionsSettings = new OptionsSettings(this.audioController.getDefaultVolume(), false, false, false);
	}
	
	@Override
	public void init() {
		this.audioController.setVolume(optionsSettings.getVolume());
		this.menu.start();		
	}


	@Override
	public void exit() {
		this.mainView.exit();
	}

	@Override
	public AudioController getAudioController() {
		return this.audioController;
	}

	@Override
	public MainView getView() {
		return this.mainView;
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
	public Rectangle2D getScreenBound() {
		// TODO Auto-generated method stub
		return this.screenBound;
	}

}
