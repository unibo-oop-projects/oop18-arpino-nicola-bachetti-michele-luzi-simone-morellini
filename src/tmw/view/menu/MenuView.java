package tmw.view.menu;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import tmw.controller.MenuController;
import tmw.view.AbstractView;
import tmw.view.FxmlFiles;

/**
 * class of the menu scene
 * 
 * @author luzzo
 */
public class MenuView extends AbstractView {
	
	private static final String MENU_VIEW = FxmlFiles.MENU.getFxmlPath();
	private final FXMLLoader loader;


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
