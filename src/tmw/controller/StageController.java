package tmw.controller;

import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Interface that handle the stage.
 *
 */
public interface StageController {

    /**
     * @return the width of the scene.
     */
    double getWidth();

    /**
     * @return the height of the scene.
     */
    double getHeight();

    /**
     * @return the current scene.
     */
    Scene getScene();

    /**
     * set the scene received as a parameter.
     * 
     * @param scene scene
     */
    void setScene(Scene scene);

    /**
     * Getter for the stage.
     * 
     * @return stage
     */
    Stage getStage();

    /**
     * Setter for full screen.
     * 
     * @param bool true if needed to set full screen, false otherwise
     */
    void setFullScreen(boolean bool);

}
