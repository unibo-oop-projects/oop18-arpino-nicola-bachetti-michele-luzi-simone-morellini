package tmw.controller.menu;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import tmw.controller.MainController;
import tmw.view.menu.MenuView;

public class MenuControllerImpl implements MenuController{
	
	private final StageController stageController;
	private final MainController controller;
	private final MenuView menuView;
	@FXML
	private Button playButton;
	@FXML
	private Button optionButton;
	@FXML
	private Button exitButton;

	/**
	 * Public constructor
	 * @param stateSelector the stage controller
	 * @param controller the main controller
	 */
	public MenuControllerImpl(StageController stageController , MainController controller) {
		this.stageController = stageController;
		this.controller = controller;
		menuView = new MenuView();
		menuView.getLoader().setController(this);
		menuView.initMenu();
	}

	@Override
	public void start() {
		this.stageController.setScene(menuView.getScene());
		System.out.println(stageController.getStage().fullScreenProperty());
		
		if(controller.getOptionsSettings().isFullScreen()) {
			stageController.getStage().setFullScreen(true);
		}
	}

	@Override
	public void toLevelMenu() {
		new SelectLevelControllerImpl(stageController,controller).start();
//		new EndLevelControllerImpl(stageController, controller).start();
		
	}

	@Override
	public void toOption() {
		final OptionController opC= new OptionControllerImpl(stageController,controller);
		opC.start();
		opC.resetSettings(controller.getOptionsSettings());
		
		
	}

	@Override
	public void quit() {
		this.controller.exit();
	}
	
}
