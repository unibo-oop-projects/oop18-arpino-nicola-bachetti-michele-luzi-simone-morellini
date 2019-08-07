package tmw.view.menu;

import javafx.fxml.FXMLLoader;
import javafx.geometry.Dimension2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Screen;

/**
 * Abstract class to implements the features and methods common to all the scenes of the menu
 * 
 * @author luzzo
 */
public abstract class AbstractMenuView {
	
	private Scene scene;
	protected FXMLLoader loader;
	private static final int MIN_WIDHT = 450;
	private static final int MIN_HEIGHT = 450;
	/*
	private static final int PREF_WIDHT = 750;
	private static final int PREF_HEIGHT = 500;
	*/
	
	/**
	 * @param root The parent containing all the nodes of the fxml file
	 */
	public void init(Parent root) {
		this.scene = new Scene(root);
	}
	
	/**
	 * @return the scene generated with the root previously received
	 */
	public Scene getScene() {
		return this.scene;
	}
	
	/**
	 * @return the FXMLLoader which contains the fxml file of the view
	 */
	public FXMLLoader getLoader() {
		return this.loader;
	}

	/**
	 * @return the minimum windows size
	 */
	public Dimension2D getMinSize() {
		return new Dimension2D(MIN_WIDHT, MIN_HEIGHT);
	}
}
