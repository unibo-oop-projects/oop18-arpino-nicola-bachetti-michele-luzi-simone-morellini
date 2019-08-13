package tmw.controller.tutorial;

import tmw.controller.world.WorldControllerImpl;
import tmw.model.world.AbstractWorld;
import tmw.view.level.RoomView;

/**
 * Class to represent the controller of the tutorial.
 */
public class TutorialController extends WorldControllerImpl {

    /**
     * @param world     world reference
     * @param levelView world view reference
     */
    public TutorialController(final AbstractWorld world, final RoomView levelView) {
        super(world, levelView);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void updateEntities(final double dt) {
        this.getPlayer().update(dt);
        this.getBulletLoaded().forEach(e -> {
            e.update(dt);
        });
        this.getEntitiesLoaded().forEach(a -> {
            a.update(dt);
        });
    }
}
