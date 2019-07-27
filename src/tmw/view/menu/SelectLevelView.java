package tmw.view.menu;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import tmw.controller.SelectLevelController;
import tmw.view.AbstractView;
import tmw.view.FxmlFiles;

/**
 * class of the scene where the level is selected
 * 
 * @author luzzo
 */
public class SelectLevelView extends AbstractView{

	private static final String SELECT_LEVEL_VIEW = FxmlFiles.SELECT_LEVEL.getFxmlPath();
	private final FXMLLoader loader;
	

	public SelectLevelView(final SelectLevelController controller) {
		this.loader = new FXMLLoader(getClass().getResource(SELECT_LEVEL_VIEW));
		this.loader.setController(controller);
		try {
			super.init(this.loader.load());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
