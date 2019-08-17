package tmw.model;

import java.util.Optional;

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

    private final GameEntityType type;
    private V2d vel;
    private double speed;
    protected int hp;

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
    }

    @Override
    public final GameEntityType getType() {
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
    public final V2d getCurrentVel() {
        return new V2d(this.vel.getX(), this.vel.getY());
    }

    @Override
    public final void takeDamage(final int damage) {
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

    @Override
    public abstract void update(Optional<P2d> newPostion);

    @Override
    public abstract void shoot();

    @Override
    public abstract boolean readyToShoot();

    /*
     * DA VEDERE L'UTILITA' public void flipVelOnY(){ this.vel = new V2d(vel.x,
     * -vel.y); }
     * 
     * public void flipVelOnX(){ this.vel = new V2d(-vel.x, vel.y); }
     */
}
