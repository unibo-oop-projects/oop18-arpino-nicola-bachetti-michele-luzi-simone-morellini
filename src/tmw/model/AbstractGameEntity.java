package tmw.model;

import java.util.Optional;
import java.util.Timer;
import java.util.TimerTask;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;

/**
 * This Class represents a skeletal for every implementation of an entity and
 * gives an implementation of every method GameEntity, except for update, shoot
 * and readyToShoot because they differ from entity to entity.
 * 
 */
public abstract class AbstractGameEntity extends BaseGameObject implements GameEntity {

    private static final int STANDARD_SIZE = 800;

    private final GameEntityType type;
    private V2d vel;
    private double speed;
    private int hp;
    private boolean shootReady;

    /**
     * Base Constructor for every entity.
     *
     * @param type      - The GameEntityType value that identify the entity
     * @param pos       - The initial position of the entity as a {@link P2d}
     * @param vel       - The initial velocity of the entity as a {@link V2d}
     * @param hp        - The health of the entity
     * @param speed     - the speed of the entity
     * @param dimension - the dimension of the entity as a {@link Dimension2D}
     */
    public AbstractGameEntity(final GameEntityType type, final P2d pos, final V2d vel, final int hp, final double speed,
            final Dimension2D dimension) {
        super(pos, dimension);
        this.type = type;
        this.vel = vel;
        this.hp = hp;
        this.speed = speed;
        this.shootReady = false;
    }

    /**
     * This method should be called when the game is resized to resize the entity
     * itself.
     * 
     * @param newDimension        - the new size of the game
     * @param speedMultiplier     - the multiplier for the speed
     * @param dimensionMultiplier - the multiplier for the dimension
     */
    protected void resizeUpdate(final Dimension2D newDimension, final double speedMultiplier,
            final double dimensionMultiplier) {
        this.dimension = new Dimension2D(dimensionMultiplier * newDimension.getWidth(),
                dimensionMultiplier * newDimension.getWidth());
        this.setSpeed((speedMultiplier * newDimension.getWidth()) / STANDARD_SIZE);
        this.setPos(new P2d(this.getCurrentPos().getX() * newDimension.getWidth() / STANDARD_SIZE,
                this.getCurrentPos().getY() * newDimension.getWidth() / STANDARD_SIZE));
    }

    private synchronized void setReadyToShoot(final boolean ready) {
        this.shootReady = ready;
    }

    /**
     * This method start the timer for the reload.
     */
    protected void startShooterTimer() {
        if (this.getReloadTime().isPresent()) {
            new Timer(true).schedule(new TimerTask() {

                @Override
                public void run() {
                    setReadyToShoot(true);
                }

            }, this.getReloadTime().get());
        }
    }

    /**
     * {@inheritDoc}
     */
    public synchronized boolean readyToShoot() {
        return this.shootReady;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public GameEntityType getType() {
        return type;
    }

    @Override
    public final void setVel(final V2d vel) {
        this.vel = new V2d(vel.getX(), vel.getY());
    }

    @Override
    public final void setSpeed(final double newSpeed) {
        this.speed = newSpeed;
    }

    @Override
    public final double getSpeed() {
        return this.speed;
    }

    @Override
    public final int getCurrentHealth() {
        return this.hp;
    }

    @Override
    public final void setHp(final int hp) {
        this.hp = hp;
    }

    @Override
    public final V2d getCurrentVel() {
        return new V2d(this.vel.getX(), this.vel.getY());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void takeDamage(final int damage) {
        if (this.hp - damage < 0) {
            this.hp = 0;
        } else {
            this.hp -= damage;
        }
    }

    @Override
    public final boolean isAlive() {
        return this.hp > 0;
    }

    @Override
    public final void destroy() {
        this.hp = 0;
    }

    /**
     * Update the position of the entity.
     */
    @Override
    public void update(final Optional<P2d> newPostion) {
        if (newPostion.isPresent()) {
            this.setPos(newPostion.get());
        }
    }

    /**
     * This method is used to get the amount of the time that the entity has to wait
     * to shoot another bullet.
     * 
     * @return - an Optional that represents the time that the entity take to
     *         reload, if it is empty it means that this entity doesn't shoot
     */
    protected abstract Optional<Integer> getReloadTime();

    /**
     * {@inheritDoc}
     */
    @Override
    public void shoot() {
        this.setReadyToShoot(false);
        this.startShooterTimer();
    }
}
