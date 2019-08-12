package tmw.controller.world;

import java.util.Observable;

import tmw.common.GameStatesList;
import tmw.controller.entities.MilkController;
import tmw.controller.level.SelectLevelController;


/**
 * This class implements {@link RoomSwitcherRoutine}. Listens to "switch" event
 * and execute switch of the room.
 *
 */
public class RoomSwitcherRoutineImpl implements RoomSwitcherRoutine {

    private final WorldController worldController;
    private final SelectLevelController levelController;

    /**
     * Public constructor.
     * 
     * @param worldController {@link WorldController} worldController from which
     *                        listen to "switch" event.
     * @param levelController {@link SelectLevelController} level controller to
     *                        which delegate switching
     */
    public RoomSwitcherRoutineImpl(final WorldController worldController, final SelectLevelController levelController) {
        this.worldController = worldController;
        this.levelController = levelController;
    }

    @Override
    public void update(final Observable o, final Object arg) {
        if (arg.equals(GameStatesList.SWITCH_ROOM)) {
            this.loadNextRoom(worldController.getPlayer());
        }
    }

    @Override
    public void loadNextRoom(final MilkController playerController) {
        this.levelController.changeRoom(playerController, new Room2(worldController));
    }

}
