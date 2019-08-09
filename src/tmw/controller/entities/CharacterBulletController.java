package tmw.controller.entities;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.GameEntity.GameEntityType;
import tmw.model.entities.BulletEntityImpl;

public class CharacterBulletController extends BulletController {

    public CharacterBulletController(WorldController worldController, P2d pos, V2d vel, int damage) {
        super(worldController, new BulletEntityImpl(GameEntityType.PLAYER_BULLET, pos, vel,
                worldController.getView().getGameRes(), damage));
    }
}
