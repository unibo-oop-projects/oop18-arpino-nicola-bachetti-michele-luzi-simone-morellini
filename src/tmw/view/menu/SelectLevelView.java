package tmw.view.menu;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import tmw.view.AbstractView;

public class SelectLevelView extends AbstractView{

	private static final String SELECT_LEVEL_VIEW = "/view/SelectLevelView.fxml";
	private final FXMLLoader loader;
	
	public SelectLevelView(/*final SelectLevelController selectLevelController*/) throws IOException {
		this.loader = new FXMLLoader(getClass().getResource(SELECT_LEVEL_VIEW));
		//this.loader.setController(selectLevelController);
		super.init(this.loader.load());
	}
}
