package tmw.controller;

import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;

/**
 * Class that handle the stage.
 *
 */
public class StageControllerImpl implements StageController {

    private final Stage stage;

    /**
     * Public constructor.
     * 
     * @param stage stage
     */
    public StageControllerImpl(final Stage stage) {
        this.stage = stage;
//        this.stage.setWidth(Screen.getPrimary().getVisualBounds().getWidth());
//        this.stage.setHeight(Screen.getPrimary().getVisualBounds().getHeight());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getWidth() {
        return this.stage.getWidth();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getHeight() {
        return this.stage.getHeight();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Scene getScene() {
        return this.stage.getScene();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setScene(final Scene scene) {
        this.stage.setScene(scene);
        this.stage.centerOnScreen();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Stage getStage() {
        return this.stage;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setFullScreen(final boolean bool) {
        if (bool) {
            Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
            this.stage.setWidth(screenBounds.getWidth());
            this.stage.setHeight(screenBounds.getHeight());
            this.stage.setFullScreen(true);
        } else {
            this.stage.setFullScreen(false);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setWidth(final double width) {
        this.stage.setWidth(width);

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setHeight(final double height) {
        this.stage.setHeight(height);

    }

}
