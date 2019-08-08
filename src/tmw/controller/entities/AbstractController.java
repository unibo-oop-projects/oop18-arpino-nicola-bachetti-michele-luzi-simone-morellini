package tmw.controller.entities;

import tmw.common.EntityDirection;
import tmw.controller.world.WorldController;
import tmw.model.GameEntity;

/**
 * 
 * This Class provides a skeletal implementation for an entity controller in the game.
 * The methods draw and getEntity are already implemented 
 *
 */
public abstract class AbstractController implements EntityController {

    protected final WorldController worldController;
    protected final GameEntity entity;

    private static final int GOING_DOWN = 0;
    private static final int GOING_LEFT = 1;
    private static final int GOING_UP = 2;
    private static final int GOING_RIGHT = 3;

    public AbstractController(final WorldController worldController, final GameEntity entity) {
        this.worldController = worldController;
        this.entity = entity;
    }

    @Override
    public void draw() {
        final double vx = this.entity.getCurrentVel().getX();
        final double vy = this.entity.getCurrentVel().getY();
        int dir = 0;

        if (vx > 0) {
            if (vx >= Math.abs(vy)) {
                dir = GOING_RIGHT;
            } else if (vy > 0) {
                dir = GOING_DOWN;
            } else {
                dir = GOING_UP;
            }
        } else {
            if (Math.abs(vx) >= Math.abs(vy)) {
                dir = GOING_LEFT;
            } else if (vy > 0) {
                dir = GOING_DOWN;
            } else {
                dir = GOING_UP;
            }
        }

        try {
            this.worldController.getView().render(this.entity, EntityDirection.getDirection(dir),
                    this.entity.getBoundary());
        } catch (IllegalArgumentException e) {
            // AGGIUNGERE LA GESTIONE DELL'ERRORE
        }
    }

    @Override
    public GameEntity getEntity() {
        return this.entity;
    }

    @Override
    public abstract void update(double dt);

    @Override
    public abstract void delete();

//    @Override
//    public abstract boolean checkIntersect();

}
