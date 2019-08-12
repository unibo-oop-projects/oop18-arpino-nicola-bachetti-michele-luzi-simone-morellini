package tmw.view.level;

import java.io.File;
import javafx.scene.image.Image;
import tmw.view.MainView;

/**
 * Specific view aspect of LevelOne. This class extends {@link AbstractLevelView}.
 * 
 * @version 1.2
 *
 */
public class RoomView extends AbstractLevelView {

    private final Image background = new Image("background" + File.separator + "simple.jpg");
    /**
     * Public constructor.
     * 
     * @param view main view reference
     */
    public RoomView(final MainView view) {
        super(view);
        super.setBackground(background);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void resetViewStack() {
        super.getMainView().getCanvas().getGraphicsContext2D().restore();
        super.getMainView().getCanvas().getGraphicsContext2D().clearRect(0, 0, this.getGameRes().getWidth(),
                this.getGameRes().getHeight());
        super.setBackground(background);
    }
}
