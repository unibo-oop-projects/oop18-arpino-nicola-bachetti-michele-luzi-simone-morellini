package tmw.model;

import javafx.geometry.Dimension2D;
import javafx.geometry.Rectangle2D;
import tmw.common.*;

public abstract class AbstractGameEntity extends BaseGameObject implements GameEntity {

    private final GameEntityType type;
    private V2d vel;
    protected int hp;
    protected double speed;

    // FINIRE L'IMPLEMENTAZIONE DI SPEED

    // Componente input
    // Componente grafica
    // Componente fisica????

    public AbstractGameEntity(GameEntityType type, P2d pos, V2d vel, int hp, double speed, Dimension2D dimension) {
        super(pos, dimension);
        this.type = type;
        this.vel = vel;
        this.hp = hp;
        this.speed = speed;
        // altri componenti
    }


    @Override
    public GameEntityType getType() {
        return type;
    }

    @Override
    public void setVel(final V2d vel) {
        this.vel = new V2d(vel.getX(), vel.getY());
    }

    @Override
    public void setSpeed(final double newSpeed) {
        this.speed = newSpeed;
    }

    @Override
    public double getSpeed() {
        return this.speed;
    }

    @Override
    public int getCurrentHealth() {
        return this.hp;
    }

    @Override
    public V2d getCurrentVel() {
        return vel;
    }

    @Override
    public void takeDamage(final int damage) {
        this.hp -= damage;
    }

    @Override
    public boolean isAlive() {
        return this.hp > 0;
    }

    @Override
    public void destroy() {
        this.hp = 0;
    }

    @Override
    public abstract void update(P2d newPostion);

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

    /*
     * public void updateInput(InputController c){ input.update(this, c); }
     * 
     * public void updatePhysics(int dt, World w){ phys.update(dt, this, w); }
     * 
     * public void updateGraphics(Graphics g){ graph.update(this, g); }
     */
}
