package tmw.controller.world;

import java.util.Observable;

import tmw.model.world.AbstractWorld;
import tmw.view.level.AbstractLevelView;

/**
 * Class of the Tutorial Controller.
 * <p>
 * Extension of {@link WorldControllerImpl}
 */
public class TutorialController extends WorldControllerImpl {

    /**
     * @param world     The model of the world
     * @param levelView The view of the level
     */
    public TutorialController(final AbstractWorld world, final AbstractLevelView levelView) {
        super(world, levelView);
        // TODO Auto-generated constructor stub
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update(final Observable o, final Object arg) {
        super.update(o, arg);
        // aggiungi eventi scriptati del tutorial
    }

}
