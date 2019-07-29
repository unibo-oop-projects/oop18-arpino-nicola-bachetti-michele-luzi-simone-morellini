package tmw.view;

/**
 * list of fxml files used in the game
 * 
 * @author luzzo
 */
public enum FxmlFiles {

	/**
	 * menu scene
	 */
	MENU("MenuView.fxml"),
	
	/**
	 * option scene
	 */
	OPTION("OptionView.fxml"),
	
	/**
	 * select level scene
	 */
	SELECT_LEVEL("SelectLevelView.fxml"),
	
	/**
	 * hud scene
	 */
	HUD("HudView.fxml"),
	
	/**
	 * end level scene
	 */
	END_LEVEL("EndLevelView.fxml"),
	
	/**
	 * credit scene
	 */
	CREDIT("CreditView.fxml");
	
	/**
	 * it doesn't matter which operating system the application is launched on,
	 * the FXMLLoader requires char "/"
	 */
	private final static String FXML_PATH = "/view/";
	
	private final String name;
	
	private FxmlFiles(final String name) {
		this.name=name;
	}
	
	public String getFxmlPath() {
		return FXML_PATH + this.name;
	}
}
