package tmw.controller.menu;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Slider;
import tmw.controller.MainController;
import tmw.view.menu.OptionView;

public class OptionControllerImpl implements OptionController{

	private final StageController stageController;
	private final MainController controller;
	private final OptionView optionView;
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
	 * Public constructor
	 * 
	 * @param stageController
	 * @param controller
	 */
	public OptionControllerImpl(StageController stageController, MainController controller) {
		this.stageController = stageController;
		this.controller = controller;
		optionView = new OptionView();
		optionView.getLoader().setController(this);
		optionView.initOption();
	}
	
	@Override
	public void start() {
		this.stageController.setScene(optionView.getScene());
		
	}

	@Override
	public void muteVolume() {
		if(muteCheckBox.isSelected()) {
			volumeSlider.setDisable(true);
			controller.getAudioController().muteVolume(true);
		}else {
			volumeSlider.setDisable(false);
			controller.getAudioController().muteVolume(false);
		}
	}

	@Override
	public void fullScreen() {
		//controller.getView().setFullScreen();
	}

	@Override
	public void goBack() {
		save();
		new MenuControllerImpl(stageController,controller).start();
		controller.setOptionsSettings(new OptionsSettings(volumeSlider.getValue(), muteCheckBox.isSelected(), fullScreenCheckBox.isSelected(),volumeSlider.isDisable()));
	}

	@Override
	public void save() {
		muteVolume();
		setVolume();
		
	}

	@Override
	public void setVolume() {
		controller.getAudioController().setVolume(volumeSlider.getValue());
	}

	@Override
	public void resetSettings(OptionsSettings settings) {
		volumeSlider.setValue(settings.getVolume());
		muteCheckBox.setSelected(settings.isMute());
		fullScreenCheckBox.setSelected(settings.isFullScreen());
		volumeSlider.setDisable(settings.isDisable());
		
	}


}
