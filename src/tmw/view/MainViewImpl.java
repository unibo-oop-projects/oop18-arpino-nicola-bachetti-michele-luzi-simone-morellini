package tmw.view;

import javafx.event.EventHandler;
import javafx.geometry.Dimension2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.stage.*;
import tmw.common.EntityDirection;
import tmw.model.GameEntity;
import tmw.model.GameEntity.GameEntityType;
import tmw.model.entities.AbbraccioEntityImpl;
import tmw.model.entities.MilkEntityImpl;
import tmw.model.entities.StelleEntityImpl;

/**
 * This is the main view of the game. Manages game rendering; for each content
 * that asks to be rendered, this class knows how to do it. It's the only one
 * class which has access to game textures.
 * 
 * @author Nicola Arpino
 * @version 1.2
 */

public class MainViewImpl implements MainView {

    private final Stage mainStage;
    private final Canvas canvas;
    private final GraphicsContext gc;
    private final Dimension2D gameResolution;

    public MainViewImpl(final Stage anyStage, Dimension2D gameViewRes) {

        this.mainStage = anyStage;
        this.gameResolution = gameViewRes;
        this.canvas = new Canvas(this.gameResolution.getWidth(), this.gameResolution.getHeight());

        this.gc = canvas.getGraphicsContext2D();
        mainStage.show();

        mainStage.setOnCloseRequest(new EventHandler<WindowEvent>() {
            @Override
            public void handle(WindowEvent event) {
                exit();
            }
        });
    }

    @Override
    public void render(Image objImage, Rectangle2D box) {
        this.gc.drawImage(objImage, box.getMaxX(), box.getMaxY(), box.getWidth(), box.getHeight());
    }

    @Override
    public void exit() {
        System.exit(0);
    }

    private int indexOfImage(EntityDirection direction) {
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
    public void render(GameEntity entity, EntityDirection direction, Rectangle2D boundary) {

        if (entity instanceof MilkEntityImpl) {
            System.out.println("Milk: " + entity.getBoundary().toString());
            this.render(utilities.ImageUtility.getMilkImages().get(this.indexOfImage(direction)), boundary);
        }

        if (entity instanceof AbbraccioEntityImpl) {
            this.render(utilities.ImageUtility.getAbbraccioImages().get(this.indexOfImage(direction)), boundary);
        }

        if (entity instanceof StelleEntityImpl) {
            this.render(utilities.ImageUtility.getStelleImages().get(this.indexOfImage(direction)), boundary);
        }

    }

    @Override
    public Canvas getCanvas() {
        return this.canvas;
    }

    @Override
    public Stage getStage() {
        return this.mainStage;
    }

    @Override
    public Dimension2D getGameResolution() {
        return this.gameResolution;
    }

    @Override
    public void render(final GameEntity entity, final Rectangle2D boundary) {

        if (entity.getType().equals(GameEntityType.BULLET)) {
            this.render(utilities.ImageUtility.getEnemyBullet(), boundary);
        }

        if (entity.getType().equals(GameEntityType.PLAYER_BULLET)) {
            this.render(utilities.ImageUtility.getPlayerBullet(), boundary);
        }
    }

}
