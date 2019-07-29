package tmw.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import tmw.view.menu.CreditView;

public class CreditControllerImpl implements CreditController{
	
	private final StageController stageController;
	private final MainController controller;
	@FXML
	private Button backButton;
	
	public CreditControllerImpl(StageController stageController , MainController controller) {
		this.stageController = stageController;
		this.controller = controller;
	}

	@Override
	public void start() {
		stageController.setScene(new CreditView(this).getScene());
	}

	@Override
	public void goBack() {
		//new MenuControllerImpl(stageController,controller).start();
		new EndLevelControllerImpl(stageController, controller).start();
	}

}
