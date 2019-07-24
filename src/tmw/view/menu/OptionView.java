package tmw.view.menu;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import tmw.view.AbstractView;

public class OptionView extends AbstractView{
	
	private static final String OPTION_VIEW = "/view/OptionView.fxml";
	private final FXMLLoader loader;
	
	public OptionView(/*final MenuController menuController*/) throws IOException {
		this.loader = new FXMLLoader(getClass().getResource(OPTION_VIEW));
		//this.loader.setController(menuController);
		super.init(this.loader.load());
	}

}
