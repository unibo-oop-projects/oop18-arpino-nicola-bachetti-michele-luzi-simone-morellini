package tmw.controller.camera;

import java.util.Optional;
import javafx.geometry.Dimension2D;
import javafx.scene.Camera;
import javafx.scene.Parent;
import tmw.common.P2d;

/**
 * Simple controller for a camera. Camera is intended to be the javaFx Camera.
 * This controller can match camera to a gameObject/entity in the gameWorld.
 * 
 * @version 1.2
 *
 */
public class CameraControllerImpl implements CameraController {

    private final Camera camera;
    private Optional<Parent> hud = Optional.empty();
    private double posX;
    private double posY;
    private Dimension2D spriteOffset = new Dimension2D(16, 16);
    private Dimension2D resolution;

    /**
     * Public constructor.
     * 
     * @param camera    camera to control
     * @param hud       parent which represents an hud 
     * @param res     game resolution
     */
    public CameraControllerImpl(final Camera camera, final Optional<Parent> hud, final Dimension2D res) {
        this.camera = camera;
        this.hud = hud;
        this.resolution = res;
        this.posX = 0;
        this.posY = 0;
    }

    @Override
    public final void followEntiy(final P2d pos) {
        this.camera.setTranslateX(pos.getX() - resolution.getWidth() / 2 + spriteOffset.getWidth());
        this.camera.setTranslateY(pos.getY() - resolution.getHeight() / 2 + spriteOffset.getHeight());

        this.posX = pos.getX();
        this.posY = pos.getY();

        this.moveHud();
    }

    @Override
    public final void moveHud() {
        if (this.hud.isPresent()) {
            this.hud.get()
                    .setTranslateX(this.getCamPosition().getX() - resolution.getWidth() / 2 + spriteOffset.getWidth());
            this.hud.get().setTranslateY(
                    this.getCamPosition().getY() - resolution.getHeight() / 2 + spriteOffset.getHeight());
        }
    }

    @Override
    public final void zoomOnPlayer(final double scaleFactor) {

        if (this.hud.isPresent()) {

            this.hud.get().setScaleX(scaleFactor);
            this.hud.get().setScaleY(scaleFactor);
        }

        this.camera.setScaleX(scaleFactor);
        this.camera.setScaleY(scaleFactor);

        this.hud.get().setLayoutX(((1 - scaleFactor) * 0.5 * resolution.getWidth()));
        this.hud.get().setLayoutY(((1 - scaleFactor) * 0.5 * resolution.getHeight()));
        this.camera.setLayoutX(((1 - scaleFactor) * 0.5 * resolution.getWidth()));
        this.camera.setLayoutY(((1 - scaleFactor) * 0.5 * resolution.getHeight()));
    }

    @Override
    public final P2d getCamPosition() {
        return new P2d(this.posX, this.posY);
    }

    @Override
    public final void setResolution(final Dimension2D res) {
        this.resolution = res;
    }

}
