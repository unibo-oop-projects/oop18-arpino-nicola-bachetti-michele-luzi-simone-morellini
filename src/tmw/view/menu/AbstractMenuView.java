package tmw.view.menu;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.geometry.Dimension2D;
import javafx.scene.Scene;

/**
 * Abstract class to implements the features and methods common to all the
 * scenes of the menu.
 */
public abstract class AbstractMenuView {

    private Scene scene;
    protected FXMLLoader loader;
    private static final int MIN_WIDHT = 450;
    private static final int MIN_HEIGHT = 450;
    /*
     * private static final int PREF_WIDHT = 750; private static final int
     * PREF_HEIGHT = 500;
     */

    /**
     * Method to initialize the view class.
     */
    public void init() {
        try {
            this.scene = new Scene(this.loader.load());
        } catch (IOException e) {
            e.printStackTrace();
        }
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
