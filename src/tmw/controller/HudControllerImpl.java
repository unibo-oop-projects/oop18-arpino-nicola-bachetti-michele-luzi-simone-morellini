package tmw.controller;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import tmw.controller.world.WorldController;
import tmw.view.hud.HudView;

public class HudControllerImpl implements HudController{
	
//	private final StageController stageController;
//	private final WorldController controller;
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
	

//	public HudControllerImpl(StageController stageController , WorldController controller) {
//		this.stageController = stageController;
//		this.controller = controller;
//	}

	@Override
	public void draw() {
//		controller.getGameWorld().getPlayer().getIntems().....   ricevo gli items
//		ogni item verrà inserito nella giusta casella
		
	}


	@Override
	public Parent getHud() {
		// TODO Auto-generated method stub
		return new HudView().getHud();
	}
}
