package tmw.view.menu;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import tmw.controller.EndLevelController;
import tmw.view.AbstractView;
import tmw.view.FxmlFiles;

/**
 * class of the end level scene
 * 
 * @author luzzo
 */
public class EndLevelView extends AbstractView {

	private static final String END_LEVEL_VIEW = FxmlFiles.END_LEVEL.getFxmlPath();
	private final FXMLLoader loader;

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
