package tmw.controller.hud;

import java.util.List;
import java.util.Optional;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import tmw.controller.world.WorldController;
import tmw.model.item.Item;
import tmw.view.hud.HudView;

public class HudControllerImpl implements HudController{
	
	private static final int DEFAULT_LIFE = 100;
	
	private final HudView hudView;
	private final WorldController worldController;
	private List<Optional<Item>> inventoryList;
	private int lifeValue = DEFAULT_LIFE;
	private int score = 0;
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
	
	/**
	 * Public constructor
	 * @param worldController
	 */
	public HudControllerImpl(final WorldController worldController) {
		hudView = new HudView();
		hudView.getLoader().setController(this);
		this.worldController = worldController;
		
	}
	
	@Override
	public void draw() {
		life.setProgress(lifeValue);
		pointsLabel.setText(Integer.toString(score));
	}

	@Override
	public Parent getHud() {
		return this.hudView.getHud();
	}

@Override
public void setValue() {
	this.score = this.worldController.getActualScore();
	this.lifeValue =this. worldController.getPlayer().getLife();
	this.inventoryList = this.worldController.getPlayer().getInventory().getAll();
	
}
	

}
