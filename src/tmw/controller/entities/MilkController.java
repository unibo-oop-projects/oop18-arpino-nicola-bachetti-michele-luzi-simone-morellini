package tmw.controller.entities;

import tmw.common.CharacterStates;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.input.PlayerInputController;
import tmw.controller.world.WorldController;
import tmw.model.entities.MilkEntity;
import tmw.model.entities.MilkEntityImpl;
import tmw.model.inventory.Inventory;
import tmw.model.inventory.InventoryImpl;

public class MilkController extends AbstractController {

    private final PlayerInputController input;
    private final Inventory inventory;

    public MilkController(WorldController worldController, final P2d pos, PlayerInputController input,
            InventoryImpl inventory) {
        super(worldController, new MilkEntityImpl(pos, new V2d(0, 0), worldController.getView().getGameRes()));
<<<<<<< HEAD

        this.input = input;
        this.inventory = inventory;
    }

    @Override
    public void update(double dt) {

=======
        this.input = input;
        this.inventory = inventory;
    }

    @Override
    public void update(final double dt) {

>>>>>>> bacovelop
        CharacterStates state = this.input.update();

        switch (state) {

        case MOVE:
            // CONTROLLO INTERSECT NUOVA POSIZIONE
            this.entity.setVel(this.input.getVel());
            P2d newPosition = this.entity.getCurrentPos()
                    .sum(this.entity.getCurrentVel().getNormalized().mul(this.entity.getSpeed()));

<<<<<<< HEAD
            if (!(newPosition.getX() > this.worldController.getGameWorld().getWorldArea().getWidth()
                    || newPosition.getY() > this.worldController.getGameWorld().getWorldArea().getHeight()
=======
            if (!((newPosition.getX() + this.entity.getBoundary().getWidth()) 
                    > this.worldController.getGameWorld().getWorldArea().getWidth()
                    || (newPosition.getY() + this.entity.getBoundary().getHeight()) 
                    > this.worldController.getGameWorld().getWorldArea().getHeight()
>>>>>>> bacovelop
                    || newPosition.getX() < 0 || newPosition.getY() < 0)) {
                this.entity.update(newPosition);
                System.out.println("PLAYER POS " + this.entity.getCurrentPos());
            }
            break;

        case SHOOT:
            this.entity.shoot();
            this.worldController.addBullet(new PlayerBulletController(this.worldController,
                    this.entity.getCentralPosition(), this.input.getVel(), ((MilkEntity) this.entity).getDamage()));
            break;

        case INVENTORY:
            this.inventory.getItem(this.input.getItem()).ifPresent(x -> x.useItem());
            break;

        default:
            break;
        }
    }

    @Override
    public void delete() {

    }
<<<<<<< HEAD

	public int getLife() {
		return this.entity.getLife();
		
	}
	
	public Inventory getInventory() {
		return this.inventory;
	}
=======
>>>>>>> bacovelop
}
