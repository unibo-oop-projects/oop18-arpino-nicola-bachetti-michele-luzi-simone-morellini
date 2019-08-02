package tmw.view.menu;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import tmw.view.FxmlFiles;

/**
 * Class of the option scene
 * <p>
 * Extension of {@link tmw.view.menu.AbstractMenuView}
 * 
 * @author luzzo
 */
public class OptionView extends AbstractMenuView{
	
	private static final String OPTION_VIEW = FxmlFiles.OPTION.getFxmlPath();

	public OptionView() {
		this.loader = new FXMLLoader(getClass().getResource(OPTION_VIEW));
	}

	public void initOption() {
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
