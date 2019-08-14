package tmw.controller;

import javafx.stage.Screen;
import tmw.controller.audio.AudioController;
import tmw.controller.audio.AudioControllerImpl;
import tmw.controller.menu.MenuControllerImpl;
import tmw.controller.menu.OptionsSettings;
import tmw.view.MainView;

/**
 * class that handle the elements in the menus.
 *
 */
public class MainControllerImpl implements MainController {

    private final MainView mainView;
    private final AudioController audioController;
    private final StageController stageController;
    private final MenuControllerImpl menu;
    private OptionsSettings optionsSettings;
    private String gameRes = String.valueOf(
            (int) Screen.getPrimary().getBounds().getWidth() + "x" + (int) Screen.getPrimary().getBounds().getHeight());

    /**
     * Public constructor.
     * 
     * @param view main view
     */
    public MainControllerImpl(final MainView view) {
        this.mainView = view;
        this.audioController = new AudioControllerImpl();
        this.stageController = new StageControllerImpl(this.mainView.getStage());
        this.menu = new MenuControllerImpl(this.stageController, this);
        this.optionsSettings = new OptionsSettings(this.audioController.getDefaultVolume(), false, false, false,gameRes);
    }

    @Override
    public void init() {
        this.audioController.setVolume(optionsSettings.getVolume());
        this.audioController.muteVolume(this.optionsSettings.isMute());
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

}
