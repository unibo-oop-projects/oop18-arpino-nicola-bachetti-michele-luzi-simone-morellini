package tmw.view.menu;

import javafx.fxml.FXMLLoader;
import tmw.view.FxmlFiles;

/**
 * Class of the option scene.
 * <p>
 * Extension of {@link tmw.view.menu.AbstractMenuView}
 */
public class OptionView extends AbstractMenuView {

    private static final String OPTION_VIEW = FxmlFiles.OPTION.getFxmlPath();

    /**
     * OptionView constructor.
     */
    public OptionView() {
        this.loader = new FXMLLoader(getClass().getResource(OPTION_VIEW));
    }
}
