package tmw.view.menu;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import tmw.view.FxmlFiles;

/**
 * Class of the end level scene
 * <p>
 * Extension of {@link tmw.view.menu.AbstractMenuView}
 * @author luzzo
 */
public class EndLevelView extends AbstractMenuView {

	private static final String END_LEVEL_VIEW = FxmlFiles.END_LEVEL.getFxmlPath();

	public EndLevelView() {
		this.loader = new FXMLLoader(getClass().getResource(END_LEVEL_VIEW));
		try {
			super.init(this.loader.load());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
