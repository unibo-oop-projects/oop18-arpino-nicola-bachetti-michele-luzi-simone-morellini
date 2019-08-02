package tmw.view.level;

import java.io.File;
import javafx.geometry.Dimension2D;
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

}
