package tmw.view.menu;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import tmw.controller.EndLevelController;
import tmw.view.FxmlFiles;

/**
 * Class of the end level scene
 * <p>
 * Extension of {@link tmw.view.menu.AbstractMenuView}
 * @author luzzo
 */
public class EndLevelView extends AbstractMenuView {

	private static final String END_LEVEL_VIEW = FxmlFiles.END_LEVEL.getFxmlPath();
	private final FXMLLoader loader;

	/**
	 * @param controller	controller of the EndLevelView
	 */
	public EndLevelView(final EndLevelController controller) {
		this.loader = new FXMLLoader(getClass().getResource(END_LEVEL_VIEW));
		this.loader.setController(controller);
		try {
			super.init(this.loader.load());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
