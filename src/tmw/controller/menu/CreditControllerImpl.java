package tmw.controller.menu;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import tmw.controller.MainController;
import tmw.controller.StageController;
import tmw.view.menu.CreditView;

/**
 * Class that handle credits display.
 *
 */
public class CreditControllerImpl implements CreditController {

    private final StageController stageController;
    private final MainController controller;
    @FXML
    private Button backButton;

    /**
     * Public constructor.
     * 
     * @param stageController stage controller
     * @param controller main controller 
     */
    public CreditControllerImpl(final StageController stageController, final MainController controller) {
        this.stageController = stageController;
        this.controller = controller;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void start() {
        stageController.setScene(new CreditView().getScene());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void goBack() {
        new MenuControllerImpl(stageController, controller).start();
        //new EndLevelControllerImpl(stageController, controller).start();
    }

}
