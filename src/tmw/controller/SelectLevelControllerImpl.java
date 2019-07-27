package tmw.controller;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import tmw.view.menu.SelectLevelView;

public class SelectLevelControllerImpl implements SelectLevelController{
	
	private final StageController stageController;
	private final MainController controller;
	private final Scene scene;
	@FXML
	private Button TutorialButton;
	@FXML
	private Button Level1Button;
	@FXML
	private Button Level2Button;
	@FXML
	private Button BossButton;
	@FXML
	private Button BackButton;
	
	public SelectLevelControllerImpl(StageController stage, MainController controller) {
		this.stageController = stage;
		this.controller = controller;
		this.scene = stageController.getScene();
	}

	@Override
	public void start() {
		this.stageController.setScene(new SelectLevelView(this).getScene() );
	}

	@Override
	public void toTutorial() {
		//parte il tutorial 
		
	}

	@Override
	public void toLevelOne() {
		// parte il primo livello
		
	}

	@Override
	public void toLevelTwo() {
		// parte il secondo livello
		
	}

	@Override
	public void toBossLevel() {
		// va al livello del boss
		
	}

	@Override
	public void goBack() {
		new MenuControllerImpl(stageController,controller).start();
		
	}

}
