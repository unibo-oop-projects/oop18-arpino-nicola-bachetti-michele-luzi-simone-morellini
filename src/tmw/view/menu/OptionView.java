package tmw.view.menu;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import tmw.controller.OptionController;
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
	private final FXMLLoader loader;
	
	/**
	 * @param controller	controller of the OptionView
	 */
	public OptionView(final OptionController controller) {
		this.loader = new FXMLLoader(getClass().getResource(OPTION_VIEW));
		this.loader.setController(controller);
		try {
			super.init(this.loader.load());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
