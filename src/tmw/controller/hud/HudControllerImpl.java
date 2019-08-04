package tmw.controller.hud;

import java.util.List;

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
	private int lifeValue = DEFAULT_LIFE;
	private int score = 0;
	@FXML
	private ProgressBar lifeBar;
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
	public HudControllerImpl() {
		hudView = new HudView();
		hudView.getLoader().setController(this);
		
	}
	
	@Override
	public void draw() {
		this.lifeBar.setProgress(lifeValue);
		this.pointsLabel.setText(Integer.toString(score));
		//data la lista faccio display di tutti i powerup
	}

	@Override
	public void setLife(int life) {
		this.lifeValue = life;
	}

	@Override
	public void setScore(int score) {
		this.score = score;
	}

	@Override
	public void setItems(List<Item> items) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Parent getHud() {
		return this.hudView.getHud();
	}
}
