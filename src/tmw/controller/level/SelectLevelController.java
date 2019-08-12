package tmw.controller.level;

import tmw.controller.entities.MilkController;
import tmw.controller.world.WorldController;
import tmw.controller.world.WorldDispenser;

/**
 * Interface that controls action related to each button present in the fxml
 * file SelectLevelView.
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
     * set the level two view and start the game with the second level.
     */
    void toLevelTwo();
    
    /**
     * changes gameRoom, this feature is not linked to any level but it's
     * general.
     */
    void changeRoom(MilkController playerController, WorldDispenser nextRoom);

    /**
     * set the boss level view and start the game with the boss and last level.
     */
    void toBossLevel();

    /**
     * return to the main menu.
     */
    void goBack();

}
