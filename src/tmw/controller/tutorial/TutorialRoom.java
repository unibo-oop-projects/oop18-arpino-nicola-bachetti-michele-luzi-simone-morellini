package tmw.controller.tutorial;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import javafx.application.Platform;
import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.entities.EnemyController;
import tmw.controller.entities.EntityController;
import tmw.controller.item.AbstractItemController;
import tmw.controller.item.ItemControllerImpl;
import tmw.controller.world.WorldController;
import tmw.controller.world.WorldDispenser;
import tmw.model.BaseGameObject;
import tmw.model.EscapeDoor;
import tmw.model.GameFactoryImpl;
import tmw.model.Trigger;
import tmw.model.VerticalTrigger;
import tmw.model.item.Item;
import tmw.model.entities.Enemy;
import tmw.model.item.consumable.HealingItem;
import tmw.model.item.consumable.HealingItemType;
import tmw.model.item.equipment.Equipment;
import tmw.model.item.equipment.EquipmentType;
import tmw.model.item.powerup.SugarCanePowerUp;
import tmw.model.item.powerup.WhiteSugarPowerUp;
import tmw.model.world.GameWorld;

/**
 * Class to represent the room of the tutorial, where the entities that populate
 * it are created.
 * <p>
 * Implementation of {@link WorldDispenser}
 */
public class TutorialRoom implements WorldDispenser {

    private final WorldController worldController;
    private final CopyOnWriteArrayList<EntityController<? extends Enemy>> entities = new CopyOnWriteArrayList<EntityController<? extends Enemy>>();
    private final CopyOnWriteArrayList<AbstractItemController> items = new CopyOnWriteArrayList<AbstractItemController>();
    private final List<BaseGameObject> obstacles = new ArrayList<>();
    private final CopyOnWriteArrayList<Trigger> triggers = new CopyOnWriteArrayList<Trigger>();
    private final EscapeDoor door;
    private final Dimension2D gameRes;

    private static final P2d ABBRACCIO_POSITION = new P2d(1700, 300);
    private static final P2d SKIMMED_POSITION = new P2d(300, 200);
    private static final P2d CHOCOLATE_POSITION = new P2d(500, 400);
    private static final P2d COFFEE_POSITION = new P2d(550, 350);
    private static final P2d SUGAR_POSITION = new P2d(700, 150);
    private static final P2d SUGAR_CANE_POSITION = new P2d(400, 300);
    private static final P2d DOOR_POSSITION = new P2d(1700, 240);
    private static final int TRIGGER1 = 150;
    private static final int TRIGGER2 = 900;
    private static final int TRIGGER3 = 1100;
    private static final int TRIGGER4 = 1200;
    private static final int TRIGGER5 = 300;
    private static final int TRIGGER6 = 400;
    private static final int TRIGGER7 = 500;
    private static final int TRIGGER8 = 700;
    private static final int TRIGGER9 = 1400;
    private static final int DURATION = 10000;

    /**
     * @param worldController The controller of the world
     */
    public TutorialRoom(final WorldController worldController) {
        this.worldController = worldController;
        this.gameRes = worldController.getView().getGameRes();
        this.door = new EscapeDoor(DOOR_POSSITION, this.gameRes);
        this.writeOnHud("Move with WASD");
    }

    private void createEntities() {
        this.items.add(new ItemControllerImpl<HealingItem>(
                new HealingItem(HealingItemType.SKIMMED_MILK, SKIMMED_POSITION, this.gameRes), worldController));
        this.items.add(new ItemControllerImpl<Item>(
                new Equipment(EquipmentType.CHOCOLATE, CHOCOLATE_POSITION, this.gameRes), worldController));
        this.items.add(new ItemControllerImpl<Item>(new Equipment(EquipmentType.COFFEE, COFFEE_POSITION, this.gameRes),
                worldController));
        this.items.add(
                new ItemControllerImpl<Item>(new WhiteSugarPowerUp(SUGAR_POSITION, this.gameRes), worldController));
        this.items.add(
                new ItemControllerImpl<Item>(new SugarCanePowerUp(SUGAR_CANE_POSITION, this.gameRes), worldController));

        this.triggers.add(new VerticalTrigger(TRIGGER4, this.worldController.getView().getGameRes()) {
            @Override
            public void activateTrigger() {
                entities.add(new EnemyController(worldController,
                        GameFactoryImpl.getInstance().createAbbraccio(ABBRACCIO_POSITION, new V2d(0, 0), gameRes)));
            }
        });

        this.triggers.add(new VerticalTrigger(TRIGGER2, this.worldController.getView().getGameRes()) {
            @Override
            public void activateTrigger() {
                writeOnHud("Press 1,2,3,4,5 to use the item");
            }
        });

        this.triggers.add(new VerticalTrigger(TRIGGER1, this.worldController.getView().getGameRes()) {
            @Override
            public void activateTrigger() {
                writeOnHud("Interact with the items to collect them");
            }
        });

        this.triggers.add(new VerticalTrigger(TRIGGER3, this.worldController.getView().getGameRes()) {
            @Override
            public void activateTrigger() {
                writeOnHud("Shoot with the arrow keys");
            }
        });

        this.triggers.add(new VerticalTrigger(TRIGGER5, this.worldController.getView().getGameRes()) {
            @Override
            public void activateTrigger() {
                writeOnHud("Milk cartoons restore life");
            }
        });

        this.triggers.add(new VerticalTrigger(TRIGGER6, this.worldController.getView().getGameRes()) {
            @Override
            public void activateTrigger() {
                writeOnHud("Sugar cane increase the speed");
            }
        });
        this.triggers.add(new VerticalTrigger(TRIGGER7, this.worldController.getView().getGameRes()) {
            @Override
            public void activateTrigger() {
                writeOnHud("Chocolate and coffee increase the damage");
            }
        });

        this.triggers.add(new VerticalTrigger(TRIGGER8, this.worldController.getView().getGameRes()) {
            @Override
            public void activateTrigger() {
                writeOnHud("Sugar increase the frequency of bullets");
            }
        });

        this.triggers.add(new VerticalTrigger(TRIGGER9, this.worldController.getView().getGameRes()) {
            @Override
            public void activateTrigger() {
                writeOnHud("Enter the doors to continue");
            }
        });
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void populateWorld(final GameWorld world) {
        this.createEntities();
        world.populateWorld(entities, items);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CopyOnWriteArrayList<EntityController<? extends Enemy>> getEntities() {
        return this.entities;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CopyOnWriteArrayList<AbstractItemController> getItems() {
        return this.items;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<BaseGameObject> getObstacles() {
        return this.obstacles;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CopyOnWriteArrayList<Trigger> getTriggers() {
        return this.triggers;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public EscapeDoor getEscapeDoor() {
        return this.door;
    }

    private void writeOnHud(final String string) {
        Platform.runLater(new Runnable() {

            @Override
            public void run() {
                worldController.getHud().setInfoLabel(string);
                new Thread() {
                    @Override
                    public void run() {
                        try {
                            sleep(DURATION);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        Platform.runLater(new Runnable() {

                            @Override
                            public void run() {
                                if (worldController.getHud().getInfoLabel().equals(string)) {
                                    worldController.getHud().setInfoLabel("");
                                }
                            }
                        });
                    }
                }.start();
            }
        });
    }
}

