package tmw.view.menu;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import tmw.controller.OptionController;
import tmw.view.AbstractView;

public class OptionView extends AbstractView{
	
	private static final String OPTION_VIEW = "/view/OptionView.fxml";
	private final FXMLLoader loader;
	
	public OptionView(final OptionController controller) {
		this.loader = new FXMLLoader(getClass().getResource(OPTION_VIEW));
		this.loader.setController(controller);
		try {
			super.init(this.loader.load());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
