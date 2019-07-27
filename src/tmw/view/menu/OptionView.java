package tmw.view.menu;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import tmw.view.AbstractView;
import tmw.view.FxmlFiles;

/**
 * class of the option scene
 * 
 * @author luzzo
 */
public class OptionView extends AbstractView{
	
	private static final String OPTION_VIEW = FxmlFiles.OPTION.getFxmlPath();
	private final FXMLLoader loader;
	
	public OptionView(/*final MenuController menuController*/) {
		this.loader = new FXMLLoader(getClass().getResource(OPTION_VIEW));
		//this.loader.setController(menuController);
		try {
			super.init(this.loader.load());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
