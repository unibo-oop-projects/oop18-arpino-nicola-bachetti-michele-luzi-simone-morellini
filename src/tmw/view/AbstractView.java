package tmw.view;

import javafx.geometry.Dimension2D;
import javafx.scene.Parent;
import javafx.scene.Scene;

public abstract class AbstractView {
	
	private Scene scene;
	private static final int MIN_WIDHT = 450;
	private static final int MIN_HEIGHT = 450;
	/*
	private static final int PREF_WIDHT = 380;
	private static final int PREF_HEIGHT = 400;
	*/
	
	public void init(Parent root) {
		this.scene= new Scene(root);
	}
	
	public Scene getScene() {
		return this.scene;
	}

	public Dimension2D getMinSize() {
		return new Dimension2D(MIN_WIDHT, MIN_HEIGHT);
	}
}
