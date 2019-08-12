package tmw.view.level;

import java.io.File;

import javafx.scene.image.Image;
import tmw.view.MainView;

/**
 * This class represents view counterpart of {@link Room2}, extends {@link AbstractLevelView}.
 * 
 * @version 1.0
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
