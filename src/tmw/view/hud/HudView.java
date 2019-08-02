package tmw.view.hud;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.GridPane;
import tmw.controller.HudController;
import tmw.view.FxmlFiles;

/**
 * Class of the hud scene
 * 
 * @author luzzo
 */
public class HudView {

	private static final String HUD_VIEW = FxmlFiles.HUD.getFxmlPath();
	private final FXMLLoader loader;
	
	/**
	 * @param controller	controller of the hud
	 */
	public HudView(final HudController controller) {
		this.loader= new FXMLLoader(getClass().getResource(HUD_VIEW));
		this.loader.setController(controller);
	}
	
	/**
	 * @return a {@link GridPane} containing the hud
	 */
	public GridPane getHud() {
		try {
			return this.loader.load();
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}
}
