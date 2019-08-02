package tmw.view.level;

import javafx.geometry.Dimension2D;
import javafx.scene.Camera;
import javafx.scene.ParallelCamera;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import tmw.controller.HudControllerImpl;
import tmw.controller.MainControllerImpl;
import tmw.controller.StageControllerImpl;
import tmw.view.MainViewImpl;
import tmw.view.hud.HudView;

/**
 * Represents the view component of a gameWorld that is not loaded
 * through fxml classes. This class provides methods common to all levels. 
 * It should be extended to create different view component for each level.
 * 
 * @author Nicola Arpino
 * @version 1.0
 */
public abstract class AbstractLevelView implements GameLevelView {

	private final Scene scene;
	private final Canvas canvas;
	private final GraphicsContext gc;
	private final Camera camera;
	private final Dimension2D gameWorldArea;
	private final StackPane stack;
	private GridPane hud;
	
	public AbstractLevelView(Dimension2D gameWorldArea) {
		this.gameWorldArea = gameWorldArea;
		this.camera = new ParallelCamera();
		this.stack = new StackPane();
		this.scene = new Scene(stack, this.gameWorldArea.getWidth(), this.gameWorldArea.getHeight());
		this.canvas = new Canvas(gameWorldArea.getWidth(), gameWorldArea.getHeight());
		this.gc = this.canvas.getGraphicsContext2D();
	    this.hud = new HudView(new HudControllerImpl(new StageControllerImpl(new Stage()), new MainControllerImpl(new MainViewImpl(new Stage(), gameWorldArea)))).getHud();
	    this.stack.getChildren().addAll(canvas,hud); 
	    this.scene.setCamera(camera);
	    
	}
	
	public void setBackground(Image img) {
		this.gc.drawImage(img,0,0);
	}
	
	@Override
	public Scene getLevelScene() {
		return this.scene;
	}

	@Override
		public Camera getCamera() {
			return this.camera;
		}
	
	@Override
		public Parent getHud() {
			return this.hud;
		}
}
