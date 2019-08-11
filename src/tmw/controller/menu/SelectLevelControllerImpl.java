package tmw.controller.menu;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.shape.Rectangle;
import tmw.controller.MainController;
import tmw.controller.audio.AudioController;
import tmw.controller.game.GameController;
import tmw.controller.game.GameControllerImpl;
import tmw.controller.world.Room;
import tmw.controller.world.TutorialRoom;
import tmw.controller.world.WorldController;
import tmw.controller.world.WorldControllerImpl;
import tmw.model.audio.AudioTracks;
import tmw.model.world.LevelOne;
import tmw.model.world.Tutorial;
import tmw.view.level.LevelOneView;
import tmw.view.level.TutorialView;
import tmw.view.menu.GenericMenuView;
import tmw.view.menu.SelectLevelView;

public class SelectLevelControllerImpl implements SelectLevelController {

    private final StageController stageController;
    private final MainController mainController;
    private final GenericMenuView levelView;
    private GameController gameController;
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

    /**
     * Public constructor.
     * 
     * @param stage
     * @param controller
     */
    public SelectLevelControllerImpl(StageController stage, MainController controller) {
        this.stageController = stage;
        this.mainController = controller;
        levelView = new SelectLevelView();
        levelView.getLoader().setController(this);
        levelView.init();
    }

    @Override
    public void start() {
        this.stageController.setScene(levelView.getScene());
//		if(mainController.getOptionsSettings().isFullScreen()) {
//			stageController.getStage().setFullScreen(true);
//		}
        setAudioSettings(mainController.getOptionsSettings(), AudioTracks.SELECT_LEVEL_TRACK);

    }

    @Override
    public void toTutorial() {
        Rectangle dim = new Rectangle(this.mainController.getView().getDefaultGameResolution().getWidth() * 2,
                this.mainController.getView().getDefaultGameResolution().getHeight());
        WorldController worldController = new WorldControllerImpl(new Tutorial(dim),
                new TutorialView(mainController.getView()));
        worldController.getGameWorld().addObserver(worldController);
        worldController.getView().addObserver(worldController);
//	        worldController.getPlayer().addObserver(worldController);
        worldController.getGameWorld().addObserver(this.mainController.getAudioController());
        worldController.loadRoom(new TutorialRoom(worldController));
        worldController.init();
        worldController.createPlayer();
        worldController.getHud().setValue();
        this.stageController.setScene(worldController.getScene());
        this.gameController = new GameControllerImpl(worldController);
        Thread gameLoop = new Thread(gameController);
        gameLoop.start();
    }

    @Override
    public void toLevelOne() {
        Rectangle dim = new Rectangle(this.mainController.getView().getDefaultGameResolution().getWidth(),
                this.mainController.getView().getDefaultGameResolution().getHeight());
        WorldController worldController = new WorldControllerImpl(new LevelOne(dim),
                new LevelOneView(mainController.getView()));
        worldController.getGameWorld().addObserver(worldController);
        worldController.getView().addObserver(worldController);
        worldController.getGameWorld().addObserver(this.mainController.getAudioController());
        worldController.loadRoom(new Room(worldController));
        worldController.init();
        worldController.createPlayer();
        worldController.getHud().setValue();
        this.stageController.setScene(worldController.getScene());
        this.gameController = new GameControllerImpl(worldController);
        Thread gameLoop = new Thread(gameController);
        mainController.getAudioController().getAudio().stopPlaying();
        gameLoop.start();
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
        new MenuControllerImpl(stageController, mainController).start();
        setAudioSettings(mainController.getOptionsSettings(), AudioTracks.MAINMENU_TRACK);

    }

    private void setAudioSettings(OptionsSettings settings, AudioTracks track) {
        final AudioController audio = this.mainController.getAudioController();
        audio.setBackgroudMusic(track);
        audio.setVolume(settings.getVolume());
        if (settings.isMute()) {
            audio.muteVolume(true);
        }
    }

}
