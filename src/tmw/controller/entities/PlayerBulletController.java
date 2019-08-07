package tmw.controller.entities;

import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.world.WorldController;

public class PlayerBulletController extends BulletController {

	public PlayerBulletController(WorldController worldController, P2d pos, V2d vel, int damage) {
		super(worldController, pos, vel, damage);
	}
	
	//OVERRIDE DELL'INTERSECT

}
