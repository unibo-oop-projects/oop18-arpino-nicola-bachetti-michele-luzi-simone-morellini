package tmw.model;

import tmw.common.P2d;
import tmw.common.V2d;

/**
 * This interface represents the base for every object in the game that needs
 * to move and has a position in the GameWorld.
 * 
 * @version 1.0
 */
public interface GameEntity extends GameObject {

    /**
     * This enumeration represents the type of GameEntity which are in this game.
     *
     */
    enum GameEntityType {
        /**
         * This value identify the main character of the game.
         */
        MILK,
        /**
         * This value represents the enemy Stella.
         */
        STELLA, 
        /**
         * This value represents the enemy Abbraccio.
         */
        ABBRACCIO, 
        /**
         * This value represents an enemy bullet, or generally a bullet that damage the main character.
         */
        BULLET, 
        /**
         * This value represents the the bullets shoot from the main character.
         */
        PLAYER_BULLET, 
        /**
         * This value represents the boss of the game.
         */
        BOSS
    }

    GameEntityType getType();

    void setVel(V2d vel);

    void setSpeed(double newSpeed);

    double getSpeed();

    int getCurrentHealth();

    void takeDamage(int damage);

    boolean isAlive();

    V2d getCurrentVel();

    void destroy();

    void update(P2d newPosition);

    void shoot();

    boolean readyToShoot();

}
