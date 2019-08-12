package tmw.view.level;

import java.io.File;

import javafx.scene.image.Image;
import tmw.controller.world.Room2;
import tmw.view.MainView;

/**
 * This class represents view counterpart of {@link Room2}.
 *
 */
public class Room2View extends AbstractLevelView {

    private final Image background = new Image("background" + File.separator + "simple.jpg");

    /**
     * Public constructor.
     * 
     * @param view main view reference
     */
    public Room2View(final MainView view) {
        super(view);
        super.setBackground(background);
    }

    @Override
    public void resetViewStack() {
        super.getMainView().getCanvas().getGraphicsContext2D().restore();
        super.getMainView().getCanvas().getGraphicsContext2D().clearRect(0, 0, this.getGameRes().getWidth(),
                this.getGameRes().getHeight());
        super.setBackground(background);
    }
}
