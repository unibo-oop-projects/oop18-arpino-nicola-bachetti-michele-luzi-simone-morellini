package tmw.view.menu;

import javafx.fxml.FXMLLoader;
import tmw.view.FxmlFiles;

/**
 * Class of the menu scene.
 * <p>
 * Extension of {@link tmw.view.menu.AbstractMenuView}
 */
public class MenuView extends AbstractMenuView {

    private static final String MENU_VIEW = FxmlFiles.MENU.getFxmlPath();

    /**
     * MenuView constructor.
     */
    public MenuView() {
        super();
        this.loader = new FXMLLoader(getClass().getResource(MENU_VIEW));
    }
}
