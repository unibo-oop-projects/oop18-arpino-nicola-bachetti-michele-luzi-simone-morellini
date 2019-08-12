package tmw.controller.menu;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Slider;
import tmw.controller.MainController;
import tmw.controller.StageController;
import tmw.view.menu.GenericMenuView;
import tmw.view.menu.OptionView;

public class OptionControllerImpl implements OptionController {

    private final StageController stageController;
    private final MainController mainController;
    private final GenericMenuView optionView;
    private OptionsSettings currentOptions;
    @FXML
    private Button saveButton;
    @FXML
    private Button backButton;
    @FXML
    private CheckBox muteCheckBox;
    @FXML
    private CheckBox fullScreenCheckBox;
    @FXML
    private Slider volumeSlider;

    /**
     * Public constructor.
     * 
     * @param stageController stage controller
     * @param controller      main controller
     */
    public OptionControllerImpl(final StageController stageController, final MainController controller) {
        this.stageController = stageController;
        this.mainController = controller;
        optionView = new OptionView();
        optionView.getLoader().setController(this);
        optionView.init();
        currentOptions = mainController.getOptionsSettings();
    }

    @Override
    public void start() {
        this.stageController.setScene(optionView.getScene());
        resetSettings(currentOptions);
        //		use for fullScreen
        //		if(mainController.getOptionsSettings().isFullScreen()) {
        //			this.stageController.getStage().setFullScreen(true);
        //		}
//        this.stageController.setFullScreen(mainController.getOptionsSettings().isFullScreen() ? true : false);
//        System.out.println(stageController.getStage().isMaximized());

    }

    @Override
    public void muteVolume() {
        if (muteCheckBox.isSelected()) {
            volumeSlider.setDisable(true);
            mainController.getAudioController().muteVolume(true);
            mainController.getOptionsSettings().setMute(true);
            mainController.getOptionsSettings().setDisable(true);
        } else {
            volumeSlider.setDisable(false);
            mainController.getAudioController().muteVolume(false);
            mainController.getOptionsSettings().setMute(false);
            mainController.getOptionsSettings().setDisable(false);
        }
    }

    @Override
    public void fullScreen() {
        if (fullScreenCheckBox.isSelected()) {
            //            stageController.getStage().setFullScreen(true);
            mainController.getOptionsSettings().setFullScreen(true);
        } else {
            //            stageController.getStage().setFullScreen(false);
            mainController.getOptionsSettings().setFullScreen(false);
        }
    }

    @Override
    public void goBack() {
        new MenuControllerImpl(stageController, mainController).start();
        mainController.setOptionsSettings(currentOptions);

    }

    @Override
    public void save() {
        muteVolume();
        setVolume();
        fullScreen();
        this.currentOptions = new OptionsSettings(volumeSlider.getValue(), muteCheckBox.isSelected(),
                fullScreenCheckBox.isSelected(), volumeSlider.isDisable());
    }

    @Override
    public void setVolume() {
        mainController.getAudioController().setVolume(volumeSlider.getValue());
    }

    @Override
    public void resetSettings(final OptionsSettings settings) {
        volumeSlider.setValue(settings.getVolume());
        muteCheckBox.setSelected(settings.isMute());
        fullScreenCheckBox.setSelected(settings.isFullScreen());
        volumeSlider.setDisable(settings.isDisable());
    }

}
