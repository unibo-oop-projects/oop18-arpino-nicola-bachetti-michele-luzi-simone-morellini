package tmw.controller.level;

import javafx.scene.image.Image;
import tmw.controller.entities.MilkController;
import tmw.controller.world.WorldDispenser;

/**
 * Interface that controls action related to the fxml file
 * {@link SelectLevelView}.
 *
 */
public interface SelectLevelController {

    /**
     * method that set the level scene in the stage.
     */
    void start();

    /**
     * set the tutorial view and start the game with the tutorial level.
     */
    void toTutorial();

    /**
     * set the level one view and start the game with the first level.
     */
    void toLevelOne();

    /**
     * 
     * Changes gameRoom, this feature is not linked to any level but it's general.
     *
     * 
     * @param playerController {@link MilkController}
     * @param dispenser        {@link WorldDispenser}
     * @param roomBackground   {@link Image}
     */
    void changeRoom(MilkController playerController, WorldDispenser dispenser, Image roomBackground);

    /**
     * set the boss level view and start the game with the boss and last level.
     */
    void toBossLevel();

    /**
     * return to the main menu.
     */
    void goBack();

}
