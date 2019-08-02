package tmw.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.shape.Rectangle;
import tmw.controller.world.Room;
import tmw.controller.world.WorldController;
import tmw.controller.world.WorldControllerImpl;
import tmw.model.audio.AudioTracks;
import tmw.model.world.LevelOne;
import tmw.view.level.LevelOneView;
import tmw.view.menu.SelectLevelView;

public class SelectLevelControllerImpl implements SelectLevelController{
	
	private final StageController stageController;
	private final MainController controller;
	private GameController game;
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
	}

	@Override
	public void start() {
		this.stageController.setScene(new SelectLevelView(this).getScene());
		setAudioSettings(controller.getAdioSettings(), AudioTracks.SELECT_LEVEL_TRACK);
		
	}

	@Override
	public void toTutorial() {
		//parte il tutorial 
//		game = new GameControllerImpl(this.controller, this.stageController, GameStatesList.TUTORIAL);
//		game.start();
//		setAudioSettings(controller.getAdioSettings(), AudioTracks.LEVELS_TRACK);
	}

	@Override
	public void toLevelOne() {

		WorldController worldController= new WorldControllerImpl(new LevelOne(new Rectangle(800, 600)),new LevelOneView(controller.getView()));
		worldController.loadRoom(new Room());
		worldController.init();
		worldController.createPlayer();
		this.stageController.setScene(worldController.getScene());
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
		setAudioSettings(controller.getAdioSettings(), AudioTracks.MAINMENU_TRACK);
		
		
	}
	
	private void setAudioSettings(AudioSettings settings, AudioTracks track) {
		final AudioController audio = this.controller.getAudioController();
		audio.setBackgroudMusic(track);
		audio.setVolume(settings.getVolume());
		if(settings.isMute()) {
			audio.muteVolume(true);
		}
	}

}
