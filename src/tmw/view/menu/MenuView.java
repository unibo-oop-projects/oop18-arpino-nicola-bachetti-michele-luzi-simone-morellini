package tmw.view.menu;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

import javafx.fxml.FXMLLoader;
import tmw.common.CharacterStates;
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
	private List<CharacterStates> commandList = new LinkedList<>();


	public MenuView() {
		this.loader = new FXMLLoader(getClass().getResource(MENU_VIEW));
		try {
			super.init(this.loader.load());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
}
