package tmw.view.menu;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import tmw.controller.CreditController;
import tmw.view.AbstractView;
import tmw.view.FxmlFiles;

/**
 * class of the credit scene
 * 
 * @author luzzo
 */
public class CreditView extends AbstractView {

	private static final String CREDIT_VIEW = FxmlFiles.CREDIT.getFxmlPath();
	private final FXMLLoader loader;
	
	public CreditView(final CreditController controller) {
		this.loader = new FXMLLoader(getClass().getResource(CREDIT_VIEW));
		this.loader.setController(controller);
		try {
			super.init(this.loader.load());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
