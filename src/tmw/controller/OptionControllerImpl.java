package tmw.controller;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import tmw.view.menu.OptionView;

public class OptionControllerImpl implements OptionController{

	private final StageController stageController;
	private final MainController controller;
	private Scene scene;
	@FXML
	private Button saveButton;
	@FXML
	private Button backButton;
	@FXML
	private CheckBox muteCheckBox;
	@FXML
	private CheckBox fullScreenCheckBox;
	
	public OptionControllerImpl(StageController stageController, MainController controller) {
		this.stageController = stageController;
		this.controller = controller;
		this.scene = this.stageController.getScene();
	}
	
	@Override
	public void start() {
		this.stageController.setScene(new OptionView(this).getScene());
		
	}

	@Override
	public void muteVolume() {
		if(muteCheckBox.isSelected()) {
			controller.getAudio().mutePlayer();
		}else {
			controller.getAudio().unMute();
		}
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
		// TODO Auto-generated method stub
		
	}

}
