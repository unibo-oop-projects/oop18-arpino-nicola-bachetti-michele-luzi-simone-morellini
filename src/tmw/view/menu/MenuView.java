package tmw.view.menu;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

import javafx.fxml.FXMLLoader;
import javafx.scene.input.KeyCode;
import tmw.common.CharacterStates;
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
	private List<CharacterStates> commandList = new LinkedList<>();


	public MenuView(final MenuController controller) {
		this.loader = new FXMLLoader(getClass().getResource(MENU_VIEW));
		this.loader.setController(controller);
		try {
			super.init(this.loader.load());
		} catch (IOException e) {
			e.printStackTrace();
		}
		onKeyPressed();
	}
	
	public void onKeyPressed() {
		super.getScene().setOnKeyPressed(e ->{
			switch (e.getCode()) {
			case LEFT:
				this.commandList.add(CharacterStates.SHOOT_LEFT);
				System.out.println(commandList);
				break;
			case RIGHT:
				this.commandList.add(CharacterStates.SHOOT_RIGHT);
				break;
				

			default:
				break;
			}
		});
	}
}
