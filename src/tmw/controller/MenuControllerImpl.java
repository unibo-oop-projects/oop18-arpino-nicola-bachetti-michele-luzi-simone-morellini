package tmw.controller;


import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import tmw.common.GameStatesList;
import tmw.view.MainView;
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

	public MenuControllerImpl(StageController stage , MainController controller) {
		this.stageController = stage;
		this.scene = stageController.getScene();
		this.controller = controller;
	}

	@Override
	public void start() {
		this.stageController.setScene(new MenuView(this).getScene());
	}

	@Override
	public void toLevelMenu() {
		//new LevelControllerImpl(stageController,Controller).start();
		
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
