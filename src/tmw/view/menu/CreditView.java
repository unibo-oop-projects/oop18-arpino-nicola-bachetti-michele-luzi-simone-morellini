package tmw.view.menu;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import tmw.controller.CreditController;
import tmw.view.FxmlFiles;

/**
 * Class of the credit scene
 * <p>
 * Extension of {@link tmw.view.menu.AbstractMenuView}
 * 
 * @author luzzo
 */
public class CreditView extends AbstractMenuView {

	private static final String CREDIT_VIEW = FxmlFiles.CREDIT.getFxmlPath();
	private final FXMLLoader loader;
	
	/**
	 * @param controller	controller of the CreditView
	 */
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
