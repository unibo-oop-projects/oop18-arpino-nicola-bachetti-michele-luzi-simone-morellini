package tmw.controller.level;

import java.util.Optional;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Dimension2D;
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
import tmw.controller.menu.EndLevelControllerImpl;
import tmw.controller.menu.MenuControllerImpl;
import tmw.controller.menu.OptionsSettings;
import tmw.controller.tutorial.TutorialController;
import tmw.controller.tutorial.TutorialRoom;
import tmw.controller.world.BossRoom;
import tmw.controller.world.Room;
import tmw.controller.world.RoomSwitcherPolicy;
import tmw.controller.world.RoomSwitcherRoutineImpl;
import tmw.controller.world.WorldControllerImpl;
import tmw.controller.world.WorldDispenser;
import tmw.model.audio.AudioTracks;
import tmw.model.world.LevelOne;
import tmw.view.level.RoomView;
import tmw.view.menu.GameOverView;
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

    private static final int LEVELS_NUM = 3;

    private final StageController stageController;
    private final MainController mainController;
    private final SelectLevelController selectLevel = this;
    private final GenericMenuView levelView;
    private final GenericMenuView gameOverView;
    private GameController gameController;
    private final WorldControllerImpl worldController;
    private final RoomView roomView;
    private int roomSwitched = 1;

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
     * @param stage          {@link StageController}
     * @param maincontroller {@link MainController}
     */
    public SelectLevelControllerImpl(final StageController stage, final MainController maincontroller) {
        this.stageController = stage;
        this.mainController = maincontroller;
        this.roomView = new RoomView(this.mainController.getView(),
                this.mainController.getView().getDefaultGameResolution());

        final Rectangle dim = new Rectangle(this.mainController.getView().getDefaultGameResolution().getWidth(),
                this.mainController.getView().getDefaultGameResolution().getHeight());

        this.worldController = new WorldControllerImpl(new LevelOne(dim), roomView);
        levelView = new SelectLevelView();
        gameOverView = new GameOverView();
        levelView.getLoader().setController(this);
        levelView.init();
        gameOverView.getLoader().setController(this);
        gameOverView.init();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void start() {
        this.stageController.setScene(levelView.getScene());
        this.stageController.setFullScreen(mainController.getOptionsSettings().isFullScreen());
        setAudioSettings(mainController.getOptionsSettings(), AudioTracks.SELECT_LEVEL_TRACK);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void toTutorial() {

        final RoomView tutorialView = new RoomView(this.mainController.getView(), new Dimension2D(1500, 500));

        final TutorialController tutorialController = new TutorialController(new LevelOne(new Rectangle(1500, 500)),
                tutorialView);

        tutorialView.setBackground(utilities.ImageUtils.getRoomBackground(Rooms.ROOM));
        tutorialController.init();
        tutorialController.getGameWorld().addObserver(tutorialController);
        tutorialController.getView().addObserver(tutorialController);
        tutorialController.getGameWorld().addObserver(this.mainController.getAudioController());
        tutorialController.initializeRoomSwitcher(Optional.empty());
        tutorialController.addObserver(new RoomSwitcherRoutineImpl(tutorialController, this));
        this.roomView.setBackground(utilities.ImageUtils.getRoomBackground(Rooms.ROOM));
        tutorialController.loadRoom(new TutorialRoom(tutorialController));
        tutorialController.createPlayer(Optional.empty());
        tutorialController.getHud().updateHudValue();
        this.stageController.setScene(tutorialController.getScene());
        this.gameController = new GameControllerImpl(tutorialController);

        this.gameLoop = new Thread(gameController);
        gameLoop.start();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void toLevelOne() {

        this.initializeWorldProperties();
//
//        this.stageController.setDimention(mainController.getOptionsSettings().getWidth(),
//                this.mainController.getOptionsSettings().getHeigth());
//        this.stageController.getStage().centerOnScreen();
        this.roomView.setBackground(utilities.ImageUtils.getRoomBackground(Rooms.ROOM));
        worldController.loadRoom(new Room(worldController));
        worldController.createPlayer(Optional.empty());
        worldController.getHud().updateHudValue();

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
        if (roomSwitched == LEVELS_NUM) {
            this.goToEndLevel();
        } else {

            Platform.runLater(new Runnable() {

                @Override
                public void run() {
                    roomView.setBackground(utilities.ImageUtils.getRoomBackground(Rooms.ROOM));
                    stageController.setDimention(mainController.getOptionsSettings().getWidth(),
                            mainController.getOptionsSettings().getHeigth());
                    stageController.getStage().centerOnScreen();
                    worldController.loadRoom(dispenser);
                    worldController.createPlayer(Optional.ofNullable(playerController));
                    playerController.getEntity().setPos(new P2d(300, 300));
                    worldController.getHud().updateHudValue();
                    worldController.initializeRoomSwitcher(Optional.empty());
                    stageController.setScene(worldController.getScene());
                    gameController = new GameControllerImpl(worldController);
                    gameLoop = new Thread(gameController);
                    gameLoop.start();
                }
            });
        }
        this.roomSwitched++;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void toBossLevel() {

        Optional<MilkController> player = Optional.ofNullable(worldController.getPlayer());

        if (!player.isPresent()) {
            this.initializeWorldProperties();
        } else {
            this.gameController.stop();
        }
        Platform.runLater(new Runnable() {

            @Override
            public void run() {
                roomView.setBackground(utilities.ImageUtils.getRoomBackground(Rooms.ROOM));
                worldController.loadRoom(new BossRoom(worldController));
                worldController.createPlayer(player);
                worldController.getHud().updateHudValue();
                stageController.setScene(worldController.getScene());
                gameController = new GameControllerImpl(worldController);
                final RoomSwitcherPolicy sw = () -> {
                    if (worldController.getEscapeDoor().isTriggered()
                            && worldController.getEscapeDoor().intersect(worldController.getPlayer().getEntity())) {
                        goToEndLevel();
                    }
                };
                worldController.initializeRoomSwitcher(Optional.ofNullable(sw));

                gameLoop = new Thread(gameController);
                mainController.getAudioController().getAudio().stopPlaying();
                gameLoop.start();

            }
        });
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

    /**
     * {@inheritDoc}
     */
    @Override
    public void initializeWorldProperties() {

        worldController.init();
        worldController.getGameWorld().addObserver(worldController);
        worldController.getView().addObserver(worldController);
        worldController.getGameWorld().addObserver(this.mainController.getAudioController());
        worldController.initializeRoomSwitcher(Optional.empty());
        worldController.addObserver(new RoomSwitcherRoutineImpl(worldController, this));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void goToGamerOver() {
        this.gameController.stop();
        Platform.runLater(new Runnable() {

            @Override
            public void run() {
                stageController.setScene(gameOverView.getScene());
            }
        });
    }

    private void goToEndLevel() {
        this.gameController.stop();
        Platform.runLater(new Runnable() {

            @Override
            public void run() {
                new EndLevelControllerImpl(stageController, worldController, mainController, selectLevel).start();

            }
        });
    }

}
