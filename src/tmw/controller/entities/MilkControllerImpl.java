package tmw.controller.entities;

import java.util.Optional;
import tmw.common.CharacterStates;
import tmw.common.EntityDirection;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.input.PlayerInputController;
import tmw.controller.item.AbstractItemController;
import tmw.controller.world.WorldController;
import tmw.model.GameObject;
import tmw.model.Obstacle;
import tmw.model.entities.MilkEntity;
import tmw.model.entities.MilkEntityImpl;
import tmw.model.inventory.Inventory;

public class MilkControllerImpl implements MilkController {

    private final WorldController worldController;
    private final MilkEntity milk;
    private final Inventory inventory;
    private final PlayerInputController input;
    private final GameObject checker;

    public MilkControllerImpl(final WorldController worldController, final P2d pos, final PlayerInputController input,
            final Inventory inventory) {
        this.milk = new MilkEntityImpl(pos, new V2d(0, 0), worldController.getView().getGameRes());
        this.inventory = inventory;
        this.input = input;
        this.worldController = worldController;
        this.checker = new IntersectChecker(pos, milk.getDimension());
    }

    @Override
    public void update(final double dt) {
        CharacterStates state = this.input.update();

        switch (state) {

        case MOVE:
            // CONTROLLO INTERSECT NUOVA POSIZIONE
            this.milk.setVel(this.input.getVel());
            final P2d newPosition = this.milk.getCurrentPos()
                    .sum(this.milk.getCurrentVel().getNormalized().mul(this.milk.getSpeed()));

            final Optional<P2d> updatePosition = this.isPositionClear(newPosition) ? Optional.of(newPosition)
                    : Optional.empty();

            this.milk.update(updatePosition);
            checkItem();
            break;

        case SHOOT:
            if (this.readyToShoot()) {
                this.shoot(this.input.getVel());
            }
            break;

        case INVENTORY:
            this.inventory.getItem(input.getItemPos()).ifPresent(x -> x.useItem(this.milk));
            this.inventory.removeItem(input.getItemPos());
            break;

        default:
            break;
        }
    }

    @Override
    public void draw() {
        final double vx = this.milk.getCurrentVel().getX();
        final double vy = this.milk.getCurrentVel().getY();
        int dir = 0;

        if (vx > 0) {
            if (vx >= Math.abs(vy)) {
                dir = 3;
            } else if (vy > 0) {
                dir = 0;
            } else {
                dir = 2;
            }
        } else {
            if (Math.abs(vx) >= Math.abs(vy)) {
                dir = 1;
            } else if (vy > 0) {
                dir = 0;
            } else {
                dir = 2;
            }
        }

        try {
            this.worldController.getView().render(this.milk, EntityDirection.getDirection(dir),
                    this.milk.getBoundary());
        } catch (IllegalArgumentException e) {
            // AGGIUNGERE LA GESTIONE DELL'ERRORE
        }
    }

    @Override
    public MilkEntity getEntity() {
        return this.milk;
    }

    @Override
    public void delete() {

    }

    @Override
    public Inventory getInventory() {
        return this.inventory;
    }

    @Override
    public int getHp() {
        return this.milk.getCurrentHealth();
    }

    private boolean readyToShoot() {
        return this.milk.readyToShoot();
    }

    private void shoot(final V2d shootDirection) {
        this.milk.shoot();
        this.worldController.addBullet(new CharacterBulletController(this.worldController,
                this.milk.getCentralPosition(), shootDirection, this.milk.getDamage()));
    }

    private boolean isPositionClear(final P2d newPosition) {

        if ((newPosition.getX() + this.milk.getBoundary().getWidth()) > this.worldController.getGameWorld()
                .getWorldArea().getWidth()
                || (newPosition.getY() + this.milk.getBoundary().getHeight()) > this.worldController.getGameWorld()
                        .getWorldArea().getHeight()
                || newPosition.getX() < 0 || newPosition.getY() < 0) {
            return false;
        }

        this.checker.setPos(newPosition);

        for (final Obstacle obs : this.worldController.getObstacleLoaded()) {
            if (obs.intersect(this.checker)) {
                return false;
            }
        }

        return true;

    }

    /**
     * private method that check if in the current player position there is a
     * collectible item.
     */
    private void checkItem() {
        for (AbstractItemController item : this.worldController.getItemLoaded()) {
            if (item.getItem().intersect(this.milk)) {
                if (!this.inventory.isFull()) {
                    this.inventory.addItem(item.getItem());
                    this.worldController.removeItem(item);
                    this.worldController.incrementScore(item.getItem().getPoints());
                }
            }
        }
    }

    @Override
    public int getMaxHp() {
        return this.milk.getMaxHp();
    }

}
