package tmw.controller;

import javafx.stage.Screen;
import tmw.controller.audio.AudioController;
import tmw.controller.audio.AudioControllerImpl;
import tmw.controller.menu.MenuController;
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
    private OptionsSettings optionsSettings;
    private final String gameRes = String.valueOf(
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
        this.optionsSettings = new OptionsSettings(this.audioController.getDefaultVolume(), false, false, false,
                this.gameRes);

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void init() {
        final MenuController menu = new MenuControllerImpl(this.stageController, this);
        this.audioController.setVolume(optionsSettings.getVolume());
        this.audioController.muteVolume(this.optionsSettings.isMute());
        menu.start();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void exit() {
        this.mainView.exit();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AudioController getAudioController() {
        return this.audioController;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public MainView getView() {
        return this.mainView;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setOptionsSettings(final OptionsSettings settings) {
        this.optionsSettings = settings;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OptionsSettings getOptionsSettings() {
        return this.optionsSettings;
    }

}
