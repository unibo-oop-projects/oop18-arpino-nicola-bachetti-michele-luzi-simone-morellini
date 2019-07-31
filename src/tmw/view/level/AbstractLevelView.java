package tmw.view.level;

import javafx.geometry.Dimension2D;
import javafx.scene.Camera;
import javafx.scene.Group;
import javafx.scene.ParallelCamera;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import tmw.controller.camera.CameraController;
import tmw.controller.camera.CameraControllerImpl;
import tmw.model.GameEntity;
import tmw.model.world.GameWorld;
import tmw.view.hud.HudView;

/**
 * Represents the view component of a gameWorld. This class provides
 * methods common to all levels. It should be extended to create
 * different view component for each level.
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
	private final CameraControllerImpl cameraController;
	private final StackPane stack;
	private GridPane hud;
	
	public AbstractLevelView(Dimension2D gameWorldArea) {
		this.gameWorldArea = gameWorldArea;
		this.camera = new ParallelCamera();
		this.stack = new StackPane();
		this.scene = new Scene(stack, this.gameWorldArea.getWidth(), this.gameWorldArea.getHeight());
		this.canvas = new Canvas(gameWorldArea.getWidth(), gameWorldArea.getHeight());
		this.gc = this.canvas.getGraphicsContext2D();
		
	    this.hud = new HudView().getHud();
	    this.cameraController = new CameraControllerImpl(camera,hud,gameWorldArea);
	    
	    this.stack.getChildren().addAll(canvas,hud); 
	    this.scene.setCamera(camera);	
	}
	
	protected void setBackground(Image img) {
		this.gc.drawImage(img, this.gameWorldArea.getWidth(), this.gameWorldArea.getHeight());
	}
	
	@Override
	public Scene getLevelScene() {
		return this.scene;
	}

	@Override
	public CameraController getCameraContoller() {
		return this.cameraController;
	}
}
