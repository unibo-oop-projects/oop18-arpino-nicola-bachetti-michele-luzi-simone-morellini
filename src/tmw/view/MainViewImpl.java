package tmw.view;

import javafx.event.EventHandler;
import javafx.geometry.Dimension2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import tmw.common.EntityDirection;
import tmw.controller.item.AbstractItemController;
import tmw.controller.item.ConsumableItemControllerImpl;
import tmw.controller.item.EquipmentItemControllerImpl;
import tmw.controller.item.SugarCaneControllerImpl;
import tmw.controller.item.WhiteSugarControllerImpl;
import tmw.model.GameEntity;
import tmw.model.GameEntity.GameEntityType;
import tmw.model.entities.AbbraccioEntityImpl;
import tmw.model.entities.MilkEntityImpl;
import tmw.model.entities.StelleEntityImpl;
import tmw.model.item.consumable.ConsumableItemType;
import tmw.model.item.equipment.EquipmentType;

/**
 * This is the main view of the game. Manages game rendering; for each content
 * that asks to be rendered, this class knows how to do it. It's the only one
 * class which has access to game textures.
 * 
 * @version 1.3
 */

public class MainViewImpl implements MainView {

    private final Stage mainStage;
    private final Canvas canvas;
    private final GraphicsContext gc;
    private Dimension2D gameResolution;

    /**
     * Public constructor.
     * 
     * @param anyStage    Stage in which main view should act
     * @param gameViewRes Game resolution
     */
    public MainViewImpl(final Stage anyStage, final Dimension2D gameViewRes) {

        this.mainStage = anyStage;
        this.gameResolution = gameViewRes;
        this.canvas = new Canvas(this.gameResolution.getWidth(), this.gameResolution.getHeight());

        this.gc = canvas.getGraphicsContext2D();
        mainStage.show();

        mainStage.setOnCloseRequest(new EventHandler<WindowEvent>() {
            @Override
            public void handle(final WindowEvent event) {
                exit();
            }
        });
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render(final Image objImage, final Rectangle2D box) {
        this.gc.drawImage(objImage, box.getMinX(), box.getMinY(), box.getWidth(), box.getHeight());
    }

    @Override
    public final void exit() {
        System.exit(0);
    }

    private int indexOfImage(final EntityDirection direction) {
        switch (direction) {
        case GOING_DOWN:
            return 0;
        case GOING_LEFT:
            return 1;
        case GOING_UP:
            return 2;
        case GOING_RIGHT:
            return 3;
        default:
            return 0;
        }
    }

    @Override
    public final void render(final GameEntity entity, final EntityDirection direction, final Rectangle2D boundary) {

        if (entity instanceof MilkEntityImpl) {
            this.render(utilities.ImageUtility.getMilkImages().get(this.indexOfImage(direction)), boundary);
        }

        if (entity instanceof AbbraccioEntityImpl) {
            this.render(utilities.ImageUtility.getAbbraccioImages().get(this.indexOfImage(direction)), boundary);
        }

        if (entity instanceof StelleEntityImpl) {
            this.render(utilities.ImageUtility.getStelleImages().get(this.indexOfImage(direction)), boundary);
        }

        if (entity.getType().equals(GameEntityType.BULLET)) {
            this.render(utilities.ImageUtility.getEnemyBullet(), boundary);
        }

        if (entity.getType().equals(GameEntityType.PLAYER_BULLET)) {
            this.render(utilities.ImageUtility.getPlayerBullet(), boundary);
        }

        if (entity.getType().equals(GameEntityType.BOSS)) {
            this.render(utilities.ImageUtility.getGoccioleImages().get(this.indexOfImage(direction)), boundary);
        }

    }

    @Override
    public final Canvas getCanvas() {
        return this.canvas;
    }

    @Override
    public final Stage getStage() {
        return this.mainStage;
    }

    @Override
    public final Dimension2D getGameResolution() {
        return this.gameResolution;
    }

    @Override
    public final void render(final AbstractItemController itemController) {
        if (itemController instanceof ConsumableItemControllerImpl) {
            if (((ConsumableItemControllerImpl) itemController).getItem().getName()
                    .equals(ConsumableItemType.LACTOSE_FREE_MILK.getName())) {
                this.render(utilities.ImageUtility.getLactoseFreeMilk(),
                        ((ConsumableItemControllerImpl) itemController).getItem().getBoundary());
            }

            if (((ConsumableItemControllerImpl) itemController).getItem().getName()
                    .equals(ConsumableItemType.WHOLE_MILK.getName())) {
                this.render(utilities.ImageUtility.getWholeMilk(),
                        ((ConsumableItemControllerImpl) itemController).getItem().getBoundary());
            }

            if (((ConsumableItemControllerImpl) itemController).getItem().getName()
                    .equals(ConsumableItemType.SKIMMED_MILK.getName())) {
                this.render(utilities.ImageUtility.getSkimmedMilk(),
                        ((ConsumableItemControllerImpl) itemController).getItem().getBoundary());
            }

        }

        if (itemController instanceof EquipmentItemControllerImpl) {

            if (((EquipmentItemControllerImpl) itemController).getType().getName()
                    .equals(EquipmentType.CHOCOLATE.getName())) {
                this.render(utilities.ImageUtility.getChocolate(),
                        ((EquipmentItemControllerImpl) itemController).getItem().getBoundary());
            }

            if (((EquipmentItemControllerImpl) itemController).getType().getName()
                    .equals(EquipmentType.COFFEE.getName())) {
                this.render(utilities.ImageUtility.getCoffe(),
                        ((EquipmentItemControllerImpl) itemController).getItem().getBoundary());
            }
        }

        if (itemController instanceof SugarCaneControllerImpl) {
            this.render(utilities.ImageUtility.getSugarCane(),
                    ((SugarCaneControllerImpl) itemController).getItem().getBoundary());
        }

        if (itemController instanceof WhiteSugarControllerImpl) {
            this.render(utilities.ImageUtility.getSugar(),
                    ((WhiteSugarControllerImpl) itemController).getItem().getBoundary());
        }
    }

    @Override
    public final void render(final GameEntity entity, final Rectangle2D boundary) {

        if (entity.getType().equals(GameEntityType.BULLET)) {
            this.render(utilities.ImageUtility.getEnemyBullet(), boundary);
        }

        if (entity.getType().equals(GameEntityType.PLAYER_BULLET)) {
            this.render(utilities.ImageUtility.getPlayerBullet(), boundary);
        }
    }

    @Override
    public final void setGameResolution() {
        this.gameResolution = new Dimension2D(Screen.getPrimary().getBounds().getWidth(),
                Screen.getPrimary().getBounds().getHeight());
    }

}
