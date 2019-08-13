package tmw.controller.menu;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import tmw.controller.MainController;
import tmw.controller.StageController;
import tmw.controller.level.SelectLevelControllerImpl;
import tmw.view.menu.GenericMenuView;
import tmw.view.menu.MenuView;

/**
 * Class that manage the main menu.
 * <p>
 * implemnets {@link MenuController}
 *
 */
public class MenuControllerImpl implements MenuController {

    private final StageController stageController;
    private final MainController mainController;
    private final GenericMenuView menuView;
    @FXML
    private Button playButton;
    @FXML
    private Button optionButton;
    @FXML
    private Button exitButton;

    /**
     * Public constructor.
     * 
     * @param stageController stage controller
     * @param controller      main controller
     */
    public MenuControllerImpl(final StageController stageController, final MainController controller) {
        this.stageController = stageController;
        this.mainController = controller;
        menuView = new MenuView();
        menuView.getLoader().setController(this);
        menuView.init();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void start() {
        this.stageController.setScene(menuView.getScene());
        //		use for fullScreen
        //		if(controller.getOptionsSettings().isFullScreen()) {
        //			stageController.getStage().setFullScreen(true);
        //		}
        //        this.stageController.setFullScreen(mainController.getOptionsSettings().isFullScreen() ? true : false);
        //        System.out.println(stageController.getStage().isMaximized());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void toLevelMenu() {
        new SelectLevelControllerImpl(stageController, mainController).start();
        //		new EndLevelControllerImpl(stageController, controller).start();

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void toOption() {
        final OptionController opC = new OptionControllerImpl(stageController, mainController);
        opC.start();
        opC.resetSettings(mainController.getOptionsSettings());

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void quit() {
        this.mainController.exit();
    }

}
