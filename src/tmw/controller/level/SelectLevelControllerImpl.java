package tmw.controller.level;

import java.util.Optional;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import tmw.common.P2d;
import tmw.controller.MainController;
import tmw.controller.StageController;
import tmw.controller.audio.AudioController;
import tmw.controller.entities.MilkController;
import tmw.controller.game.GameController;
import tmw.controller.game.GameControllerImpl;
import tmw.controller.menu.MenuControllerImpl;
import tmw.controller.menu.OptionsSettings;
import tmw.controller.world.Room;
import tmw.controller.world.RoomSwitcherRoutineImpl;
import tmw.controller.world.TutorialRoom;
import tmw.controller.world.WorldControllerImpl;
import tmw.controller.world.WorldDispenser;
import tmw.model.audio.AudioTracks;
import tmw.model.world.LevelOne;
import tmw.model.world.Tutorial;
import tmw.view.level.RoomView;
import tmw.view.menu.GenericMenuView;
import tmw.view.menu.SelectLevelView;
import utilities.Rooms;

public class SelectLevelControllerImpl implements SelectLevelController {

    private final StageController stageController;
    private final MainController mainController;
    private final GenericMenuView levelView;
    private GameController gameController;
    private WorldControllerImpl worldController;
    private RoomView roomView;
    
    private Thread gameLoop;
    @FXML
    private Button tutorialButton;
    @FXML
    private Button level1Button;
    @FXML
    private Button level2Button;
    @FXML
    private Button bossButton;
    @FXML
    private Button backButton;

    /**
     * Public constructor.
     * 
     * @param stage      stage
     * @param controller main controller
     */
    public SelectLevelControllerImpl(final StageController stage, final MainController controller) {
        this.stageController = stage;
        this.mainController = controller;
        this.roomView = new RoomView(this.mainController.getView());
        Rectangle dim = new Rectangle(this.mainController.getView().getDefaultGameResolution().getWidth() * 2,
                this.mainController.getView().getDefaultGameResolution().getHeight());
        this.worldController = new WorldControllerImpl(new LevelOne(dim), roomView);
        levelView = new SelectLevelView();
        levelView.getLoader().setController(this);
        levelView.init();
        
    }

    @Override
    public void start() {
        this.stageController.setScene(levelView.getScene());
        // if(mainController.getOptionsSettings().isFullScreen()) {
        // stageController.getStage().setFullScreen(true);
        // }
        setAudioSettings(mainController.getOptionsSettings(), AudioTracks.SELECT_LEVEL_TRACK);
//        this.stageController.setFullScreen(mainController.getOptionsSettings().isFullScreen() ? true : false);
//        System.out.println(stageController.getStage().isMaximized());
    }

    @Override
    public void toTutorial() {
        Rectangle dim = new Rectangle(this.mainController.getView().getDefaultGameResolution().getWidth() * 2,
                this.mainController.getView().getDefaultGameResolution().getHeight());
        WorldControllerImpl worldController = new WorldControllerImpl(new Tutorial(dim), roomView);
        worldController.getGameWorld().addObserver(worldController);
        worldController.getView().addObserver(worldController);
        // worldController.getPlayer().addObserver(worldController);
        worldController.getGameWorld().addObserver(this.mainController.getAudioController());
        worldController.loadRoom(new TutorialRoom(worldController));
        worldController.init();
        worldController.createPlayer(Optional.empty());
        worldController.getHud().updateHudValue();
        this.stageController.setScene(worldController.getScene());
        this.gameController = new GameControllerImpl(worldController);

        this.gameLoop = new Thread(gameController);
        gameLoop.start();
    }

    @Override
    public void toLevelOne() {
        Rectangle dim = new Rectangle(this.mainController.getView().getDefaultGameResolution().getWidth(),
                this.mainController.getView().getDefaultGameResolution().getHeight());
//        WorldControllerImpl worldController = new WorldControllerImpl(new LevelOne(dim), roomView);
        this.roomView.setBackground(utilities.ImageUtility.getRoomBackground(Rooms.ROOM));
        worldController.getGameWorld().addObserver(worldController);
        worldController.getView().addObserver(worldController);
        worldController.getGameWorld().addObserver(this.mainController.getAudioController());
        worldController.loadRoom(new Room(worldController));
        worldController.init();
        worldController.createPlayer(Optional.empty());
        worldController.getHud().updateHudValue();
        worldController.initializeRoomSwitcher();
        worldController.addObserver(new RoomSwitcherRoutineImpl(worldController, this));
        this.stageController.setScene(worldController.getScene());
        this.gameController = new GameControllerImpl(worldController);

        this.gameLoop = new Thread(gameController);
        mainController.getAudioController().getAudio().stopPlaying();
        gameLoop.start();
    }

    @Override
    public final void changeRoom(final MilkController playerController, final WorldDispenser dispenser,
            final Image levelBackground) {

        this.gameController.stop();

        Rectangle dim = new Rectangle(this.mainController.getView().getDefaultGameResolution().getWidth() * 2,
                this.mainController.getView().getDefaultGameResolution().getHeight());

        Platform.runLater(new Runnable() {

            @Override
            public void run() {
                //WorldControllerImpl worldController = new WorldControllerImpl(new LevelOne(dim), roomView);

                roomView.setBackground(utilities.ImageUtility.getRoomBackground(Rooms.ROOM));
//                worldController.getGameWorld().addObserver(worldController);
//                worldController.getView().addObserver(worldController);
//                worldController.getGameWorld().addObserver(mainController.getAudioController());
                worldController.loadRoom(dispenser);
                worldController.init();
                worldController.createPlayer(Optional.ofNullable(playerController));
                playerController.getEntity().setPos(new P2d(300, 300));
                worldController.getHud().updateHudValue();
                worldController.initializeRoomSwitcher();
                stageController.setScene(worldController.getScene());
                gameController = new GameControllerImpl(worldController);
                gameLoop = new Thread(gameController);
                gameLoop.start();
            }
        });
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

    private void setAudioSettings(final OptionsSettings settings, final AudioTracks track) {
        final AudioController audio = this.mainController.getAudioController();
        audio.setBackgroudMusic(track);
        audio.setVolume(settings.getVolume());
        if (settings.isMute()) {
            audio.muteVolume(true);
        }
    }

}
