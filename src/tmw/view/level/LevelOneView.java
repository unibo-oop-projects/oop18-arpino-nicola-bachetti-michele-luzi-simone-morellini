package tmw.view.level;

import java.io.File;
import javafx.scene.image.Image;
import tmw.view.MainView;

/**
 * 
 * @author Nicola Arpino
 * @version 1.0
 *
 */
public class LevelOneView extends AbstractLevelView{
	
	private final Image background = new Image("background" + File.separator + "simple.jpg");
	
	public LevelOneView(MainView view) {
		super(view);
		super.setBackground(background);
	}
	
	@Override
	public void resetViewStack() {
		super.mainView.getCanvas().getGraphicsContext2D().clearRect(0, 0, this.getGameRes().getWidth(), this.getGameRes().getHeight());
		super.setBackground(background);
	}
}
