package tmw.controller;


import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import tmw.view.menu.MenuView;

public class MenuControllerImpl implements MenuController{
	
	private final StageController stageController;
	private final MainController controller;
	private Scene scene;
	@FXML
	private Button playButton;
	@FXML
	private Button optionButton;
	@FXML
	private Button exitButton;

	/**
	 * 
	 * @param stateSelector the stage controller
	 * @param controller the main controller
	 */
	public MenuControllerImpl(StageController stateSelector , MainController controller) {
		this.stageController = stateSelector;
		this.scene = stageController.getScene();
		this.controller = controller;
	}

	@Override
	public void start() {
		this.stageController.setScene(new MenuView(this).getScene());
	}

	@Override
	public void toLevelMenu() {
		new SelectLevelControllerImpl(stageController,controller).start();
		
	}

	@Override
	public void toOption() {
		new OptionControllerImpl(stageController,controller).start();
		
	}

	@Override
	public void quit() {
		this.controller.exit();
	}
	
}
