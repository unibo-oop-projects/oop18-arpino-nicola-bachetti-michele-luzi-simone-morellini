package tmw.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Slider;
import tmw.view.menu.OptionView;

public class OptionControllerImpl implements OptionController{

	private final StageController stageController;
	private final MainController controller;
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
	
	public OptionControllerImpl(StageController stageController, MainController controller) {
		this.stageController = stageController;
		this.controller = controller;
	}
	
	@Override
	public void start() {
		this.stageController.setScene(new OptionView(this).getScene());
		
	}

	@Override
	public void muteVolume() {
		controller.getAudioController().muteVolume(muteCheckBox, volumeSlider);
	}

	@Override
	public void fullScreen() {
		//controller.getView().setFullScreen();
	}

	@Override
	public void goBack() {
		new MenuControllerImpl(stageController,controller).start();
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

}
