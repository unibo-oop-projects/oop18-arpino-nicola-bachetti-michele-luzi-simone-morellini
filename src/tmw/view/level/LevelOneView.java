package tmw.view.level;

import java.io.File;
import javafx.geometry.Dimension2D;
import javafx.scene.image.Image;

public class LevelOneView extends AbstractLevelView{
	
	private final Image background = new Image("background" + File.separator + "simple.jpg");

	public LevelOneView(Dimension2D gameWorldArea) {
		super(gameWorldArea);
		super.setBackground(background);

	}

}
