package tmw.view.level;

import java.io.File;

import javafx.scene.image.Image;
import tmw.view.MainView;

/**
 * Class of view of the tutorial.
 */
public class TutorialView extends AbstractLevelView {

    private final Image background = new Image("background" + File.separator + "simple.jpg");

    /**
     * @param view The MainView
     */
    public TutorialView(final MainView view) {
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
