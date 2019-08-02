package tmw.view.menu;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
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
	
	public CreditView() {
		this.loader = new FXMLLoader(getClass().getResource(CREDIT_VIEW));
		try {
			super.init(this.loader.load());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
