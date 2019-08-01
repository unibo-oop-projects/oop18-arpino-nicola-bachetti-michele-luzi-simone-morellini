package tmw.controller;

import com.sun.xml.internal.ws.org.objectweb.asm.Label;

import javafx.fxml.FXML;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class HudControllerImpl implements HudController{
	
	private final StageController stageController;
	private final MainController controller;
	@FXML
	private ProgressBar life;
	@FXML
	private Pane pane1;
	@FXML
	private Pane pane2;
	@FXML
	private Pane pane3;
	@FXML
	private Pane pane4;
	@FXML
	private Pane pane5;
	@FXML
	private ImageView item1;
	@FXML
	private ImageView item2;
	@FXML
	private ImageView item3;
	@FXML
	private ImageView item4;
	@FXML
	private ImageView item5;
	@FXML
	private javafx.scene.control.Label pointsLabel;
	@FXML
	private javafx.scene.control.Label dialogLabel;
	

	public HudControllerImpl(StageController stageController , MainController controller) {
		this.stageController = stageController;
		this.controller = controller;
	}
	
	@Override
	public void start() {
		
	}

	@Override
	public void useItem() {
		
	}

	@Override
	public void setScore() {
//		pointsLabel.setText(gameController.getScore());
	}

	@Override
	public void setLife() {
//		life.setProgress(gameController.getCharacter().getLife());
		
	}

}
