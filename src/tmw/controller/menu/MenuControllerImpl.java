package tmw.controller.menu;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import tmw.controller.MainController;
import tmw.controller.StageController;
import tmw.controller.level.SelectLevelControllerImpl;
import tmw.view.menu.GenericMenuView;
import tmw.view.menu.MenuView;

public class MenuControllerImpl implements MenuController {

    private final StageController stageController;
    private final MainController controller;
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
 * @param controller main controller
 */
    public MenuControllerImpl(final StageController stageController, final MainController controller) {
        this.stageController = stageController;
        this.controller = controller;
        menuView = new MenuView();
        menuView.getLoader().setController(this);
        menuView.init();
    }

    @Override
    public void start() {
        this.stageController.setScene(menuView.getScene());
        //		use for fullScreen
        //		if(controller.getOptionsSettings().isFullScreen()) {
        //			stageController.getStage().setFullScreen(true);
        //		}
    }

    @Override
    public void toLevelMenu() {
        new SelectLevelControllerImpl(stageController, controller).start();
        //		new EndLevelControllerImpl(stageController, controller).start();

    }

    @Override
    public void toOption() {
        final OptionController opC = new OptionControllerImpl(stageController, controller);
        opC.start();
        opC.resetSettings(controller.getOptionsSettings());

    }

    @Override
    public void quit() {
        this.controller.exit();
    }

}
