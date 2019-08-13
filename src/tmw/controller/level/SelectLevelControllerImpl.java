package tmw.controller.level;

import java.util.Optional;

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
import tmw.controller.tutorial.TutorialController;
import tmw.controller.tutorial.TutorialRoom;
import tmw.controller.world.Room;
import tmw.controller.world.WorldController;
import tmw.controller.world.WorldControllerImpl;
import tmw.controller.world.WorldDispenser;
import tmw.model.audio.AudioTracks;
import tmw.model.world.LevelOne;
import tmw.model.world.Tutorial;
import tmw.view.level.RoomView;
import tmw.view.menu.GenericMenuView;
import tmw.view.menu.SelectLevelView;
import utilities.Rooms;

/**
 * Class witch permit to chose between levels.
 * <p>
 * Implementation of {@link SelectLevelController}
 *
 */
public class SelectLevelControllerImpl implements SelectLevelController {

    private final StageController stageController;
    private final MainController mainController;
    private final GenericMenuView levelView;
    private GameController gameController;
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
     * @param stage          {@link StageController}
     * @param maincontroller {@link MainController}
     */
    public SelectLevelControllerImpl(final StageController stage, final MainController maincontroller) {
        this.stageController = stage;
        this.mainController = maincontroller;
        levelView = new SelectLevelView();
        levelView.getLoader().setController(this);
        levelView.init();
    }

    /**
     * {@inheritDoc}
     */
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

    /**
     * {@inheritDoc}
     */
    @Override
    public void toTutorial() {
        Rectangle dim = new Rectangle(this.mainController.getView().getDefaultGameResolution().getWidth() * 2,
                this.mainController.getView().getDefaultGameResolution().getHeight());
        WorldController worldController = new TutorialController(new Tutorial(dim),
                new RoomView(mainController.getView(), utilities.ImageUtility.getRoomBackground(Rooms.ROOM)));
        worldController.getGameWorld().addObserver(worldController);
        worldController.getView().addObserver(worldController);
        worldController.getGameWorld().addObserver(this.mainController.getAudioController());
        worldController.loadRoom(new TutorialRoom(worldController));
        worldController.init();
        worldController.createPlayer(Optional.empty());
        worldController.getHud().updateHudValue();
        this.stageController.setScene(worldController.getScene());
        this.gameController = new GameControllerImpl(worldController);
        Thread gameLoop = new Thread(gameController);
        gameLoop.start();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void toLevelOne() {
        Rectangle dim = new Rectangle(this.mainController.getView().getDefaultGameResolution().getWidth(),
                this.mainController.getView().getDefaultGameResolution().getHeight());
        WorldController worldController = new WorldControllerImpl(new LevelOne(dim),
                new RoomView(mainController.getView(), utilities.ImageUtility.getRoomBackground(Rooms.ROOM)));
        worldController.getGameWorld().addObserver(worldController);
        worldController.getView().addObserver(worldController);
        worldController.getGameWorld().addObserver(this.mainController.getAudioController());
        worldController.loadRoom(new Room(worldController));
        worldController.init();
        worldController.createPlayer(Optional.empty());
        worldController.getHud().updateHudValue();
        this.stageController.setScene(worldController.getScene());
        this.gameController = new GameControllerImpl(worldController);
        Thread gameLoop = new Thread(gameController);
        mainController.getAudioController().getAudio().stopPlaying();
        gameLoop.start();
    }

    @Override
    public final void changeRoom(final MilkController playerController, final WorldDispenser dispenser,
            final Image levelBackground) {
        Rectangle dim = new Rectangle(this.mainController.getView().getDefaultGameResolution().getWidth() * 2,
                this.mainController.getView().getDefaultGameResolution().getHeight());

        WorldController worldController = new WorldControllerImpl(new LevelOne(dim),
                new RoomView(mainController.getView(), levelBackground));

        worldController.getGameWorld().addObserver(worldController);
        worldController.getView().addObserver(worldController);
        worldController.getGameWorld().addObserver(this.mainController.getAudioController());
        worldController.loadRoom(dispenser);
        worldController.init();
        playerController.getEntity().setPos(new P2d(300, 300));
        worldController.createPlayer(Optional.ofNullable(playerController));
        worldController.getHud().updateHudValue();
        this.stageController.setScene(worldController.getScene());
        this.gameController = new GameControllerImpl(worldController);
        Thread gameLoop = new Thread(gameController);
        gameLoop.start();
    }

    @Override
    public void toBossLevel() {
        // va al livello del boss

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void goBack() {
        new MenuControllerImpl(stageController, mainController).start();
        setAudioSettings(mainController.getOptionsSettings(), AudioTracks.MAINMENU_TRACK);

    }

    /**
     * Setter for audio settings.
     * 
     * @param settings {@link OptionsSettings}
     * @param track    {@link AudioTracks}
     */
    private void setAudioSettings(final OptionsSettings settings, final AudioTracks track) {
        final AudioController audio = this.mainController.getAudioController();
        audio.setBackgroudMusic(track);
        audio.setVolume(settings.getVolume());
        if (settings.isMute()) {
            audio.muteVolume(true);
        }
    }

}
