package tmw.controller.entities;

import tmw.controller.MainController;
import tmw.controller.world.WorldController;
import tmw.model.GameEntity;

public class BossController extends AbstractController implements EnemyController {

    public BossController(MainController mainController, WorldController worldController, GameEntity entity) {
        super(worldController, entity);
        // TODO Auto-generated constructor stub
    }

    @Override
    public void delete() {
        // TODO Auto-generated method stub

    }

    @Override
    public void update(double dt) {
        // TODO Auto-generated method stub

    }

    @Override
    public void draw() {
        super.draw();
    }

    @Override
    public boolean readyToShoot() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void shoot() {
        // TODO Auto-generated method stub

    }

}
