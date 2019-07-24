package tmw.view.menu;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import tmw.view.AbstractView;

public class MenuView extends AbstractView {
	
	private static final String MENU_VIEW = "/view/MenuView.fxml";
	private final FXMLLoader loader;

	public MenuView(/*final OptionController optionController*/) throws IOException {
		this.loader = new FXMLLoader(getClass().getResource(MENU_VIEW));
		//this.loader.setController(optionController);
		super.init(this.loader.load());
	}

}
