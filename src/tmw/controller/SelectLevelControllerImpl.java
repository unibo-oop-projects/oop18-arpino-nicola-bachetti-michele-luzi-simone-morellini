package tmw.controller;

import javafx.fxml.FXML;
import javafx.geometry.Dimension2D;
import javafx.scene.control.Button;
import javafx.scene.shape.Rectangle;
import tmw.controller.world.WorldControllerImpl;
import tmw.model.audio.AudioTracks;
import tmw.model.world.LevelOne;
import tmw.view.level.LevelOneView;
import tmw.view.menu.SelectLevelView;

public class SelectLevelControllerImpl implements SelectLevelController{
	
	private final StageController stageController;
	private final MainController controller;
	private final GameController gameController;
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
		this.gameController = new GameControllerImpl(controller.getView());
	}

	@Override
	public void start() {
		this.stageController.setScene(new SelectLevelView(this).getScene());
		this.controller.getAudioController().setBackgroudMusic(AudioTracks.LEVEL_TRACK);
	}

	@Override
	public void toTutorial() {
		//parte il tutorial 
		
	}

	@Override
	public void toLevelOne() {
		//TESTIING/////////////////
		this.stageController.setScene(new WorldControllerImpl(new LevelOne(new Rectangle(800, 600)),new LevelOneView(new Dimension2D(800, 600))).getScene());
		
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
		this.controller.getAudioController().setBackgroudMusic(AudioTracks.MAINMENU_TRACK);
		
	}

}
