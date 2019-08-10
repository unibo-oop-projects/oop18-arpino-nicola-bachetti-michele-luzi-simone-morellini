package tmw.model;

import javafx.geometry.Dimension2D;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.model.GameEntity.GameEntityType;
import tmw.model.entities.AbbraccioEntityImpl;
import tmw.model.entities.BulletEntity;
import tmw.model.entities.BulletEntityImpl;
import tmw.model.entities.Enemy;
import tmw.model.entities.MilkEntity;
import tmw.model.entities.MilkEntityImpl;
import tmw.model.entities.StelleEntityImpl;

/**
 * Implementation of the GameFActory interface.
 *
 */
public class GameFactoryImpl implements GameFactory {

    private static GameFactoryImpl instance;

    /**
     * This Class is implemented as a Singleton and this method is used to get an
     * instance of the Class. This Singleton has a lazy behavior, so the only of
     * this Class is created only when it's requested.
     * 
     * @return the instance of this Singleton
     */
    public static GameFactoryImpl getInstance() {
        if (instance == null) {
            instance = new GameFactoryImpl();
        }
        return instance;
    }

    @Override
    public final MilkEntity createMilk(final P2d pos, final V2d vel, final Dimension2D fieldSize) {
        return new MilkEntityImpl(pos, vel, fieldSize);
    }

    @Override
    public final BulletEntity createEnemyBullet(final P2d pos, final V2d vel, final Dimension2D fieldSize) {
        return new BulletEntityImpl(pos, vel, fieldSize);
    }

    @Override
    public final BulletEntity createCharacterBullet(final P2d pos, final V2d vel, final Dimension2D fieldSize,
            final int damage) {
        return new BulletEntityImpl(GameEntityType.PLAYER_BULLET, pos, vel, fieldSize, damage);
    }

    @Override
    public final Enemy createAbbraccio(final P2d pos, final V2d vel, final Dimension2D fieldSize) {
        return new AbbraccioEntityImpl(pos, vel, fieldSize);
    }

    @Override
    public final Enemy createStelle(final P2d pos, final V2d vel, final Dimension2D fieldSize) {
        return new StelleEntityImpl(pos, vel, fieldSize);
    }
    // DA FINIRE CON IL RESTO DELL'ENUM
}
