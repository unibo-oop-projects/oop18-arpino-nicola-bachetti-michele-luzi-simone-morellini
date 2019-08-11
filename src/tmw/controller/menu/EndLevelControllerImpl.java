package tmw.controller.menu;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import tmw.controller.MainController;
import tmw.controller.StageController;
import tmw.view.menu.EndLevelView;

public class EndLevelControllerImpl implements EndLevelController{
	
	private final StageController stageController;
	private final MainController controller;
	@FXML
	private Button nextButton;
	@FXML
	private Button menuButton;
	@FXML
	private javafx.scene.control.Label pointsLabel;
	
	/**
	 * Public constructor
	 * @param stageController
	 * @param controller
	 */
	public EndLevelControllerImpl(StageController stageController , MainController controller) {
		this.stageController = stageController;
		this.controller = controller;
	}

	@Override
	public void start() {
		this.stageController.setScene(new EndLevelView().getScene());
	}

	@Override
	public void finalScore() {
		//pointsLabel.setText(controller.getScore());
	}

	@Override
	public void goToMenu() {
		new MenuControllerImpl(stageController,controller).start();
	}

	@Override
	public void next() {
		//if(level == LEVEL_BOSS)....
		
	}
	
}
