package tmw.view.menu;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import tmw.controller.MenuController;
import tmw.view.FxmlFiles;

/**
 * Class of the menu scene
 * <p>
 * Extension of {@link tmw.view.menu.AbstractMenuView}
 * 
 * @author luzzo
 */
public class MenuView extends AbstractMenuView {
	
	private static final String MENU_VIEW = FxmlFiles.MENU.getFxmlPath();
	private final FXMLLoader loader;

	/**
	 * @param controller	controller of the MenuView
	 */
	public MenuView(final MenuController controller) {
		this.loader = new FXMLLoader(getClass().getResource(MENU_VIEW));
		this.loader.setController(controller);
		try {
			super.init(this.loader.load());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
