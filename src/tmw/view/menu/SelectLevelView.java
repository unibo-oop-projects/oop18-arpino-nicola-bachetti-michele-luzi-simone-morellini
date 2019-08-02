package tmw.view.menu;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import tmw.view.FxmlFiles;

/**
 * Class of the scene where the level is selected
 * <p>
 * Extension of {@link tmw.view.menu.AbstractMenuView}
 * 
 * @author luzzo
 */
public class SelectLevelView extends AbstractMenuView{

	private static final String SELECT_LEVEL_VIEW = FxmlFiles.SELECT_LEVEL.getFxmlPath();

	public SelectLevelView() {
		this.loader = new FXMLLoader(getClass().getResource(SELECT_LEVEL_VIEW));
	}
	
	public void initLevels() {
		try {
			super.init(this.loader.load());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public FXMLLoader getLoader() {
		return this.loader;
	}
}
