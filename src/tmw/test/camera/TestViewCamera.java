package tmw.test.camera;

import java.io.File;

import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.Camera;
import javafx.scene.Group;
import javafx.scene.ParallelCamera;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.effect.BlendMode;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Scale;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import tmw.common.V2d;
import tmw.controller.camera.CameraController;
import tmw.model.GameEntity;
import tmw.model.GameFactory;
import tmw.model.GameModelImpl;
import tmw.view.hud.HudView;

/**
 * This class is a simple view in which there is a camera.
 * It's goal is to check, by starting this view in the game,
 * if the camera follows an object moving.
 * 
 * @author Nicola Arpino
 * @version 1.0
 */
public class TestViewCamera {

	private final Stage mainStage;
	private final Group root;
	private final Scene scene;
	private final Canvas canvas;
	private final GraphicsContext gc;
	private final Camera camera;
	private final Dimension2D gameRes;
	private final CameraController cameraController;
	private final StackPane stack;
	
	//used to center player on the screen
	private final Dimension2D deltaPosition = new Dimension2D(16, 16);
	
	//HUD
	private final GridPane hud;
	
	private int i = 0;
	
	/**
	 * Public constructor
	 * 
	 * @param anyStage stage of the javafx application
	 * @param gameViewRes game resolution
	 */
	
	public TestViewCamera(final Stage anyStage, Dimension2D gameViewRes) {
		this.gameRes = gameViewRes;
		this.root = new Group();
		this.camera = new ParallelCamera();
		this.stack = new StackPane();
		this.scene = new Scene(stack, gameViewRes.getWidth(), gameRes.getHeight());
		this.mainStage = anyStage;
		
		//canvas on which render the game
		this.canvas = new Canvas(this.gameRes.getWidth(), this.gameRes.getHeight());
	    this.gc = canvas.getGraphicsContext2D();
	    
	    //HUD, it's an overlay panel which should display game info
	    this.hud = new HudView().getHud();
	    this.cameraController = new CameraController(camera,hud);
	    
	    //Stack panel, represents the whole scene made by multiple levels
	    this.stack.getChildren().addAll(canvas,hud); 
	    this.scene.setCamera(camera);
	    mainStage.setScene(scene);
	    mainStage.show();
	    
	    //call the test method
	    this.testFollowing();
	    
		mainStage.setOnCloseRequest(new EventHandler<WindowEvent>() {
			@Override
			public void handle(WindowEvent event) {
				Platform.exit();	
			}
		});
	}
	
	/**
	 * This is the test method. It moves an object and
	 * according to his position, moves also camera.
	 * 
	 */
	public void testFollowing() {
		
		GameEntity obj = GameFactory.getInstance().createMilk(new Point2D(0, 0), new V2d(0, 0),this.gameRes);
		this.scene.setFill(Color.BLACK);
		Image back = new Image("background/simple.jpg");
		this.gc.drawImage(back,0,0);
		this.camera.setClip(new Rectangle(this.gameRes.getWidth(), this.gameRes.getHeight()));
		
		scene.setOnKeyPressed(e -> {
		    if (e.getCode() == KeyCode.SPACE) {
		    	obj.setPos(new Point2D(i, i));
				this.gc.drawImage(new Image("images" + File.separator + "pandistelle_down.png"), i, i);
				this.cameraController.followEntiy(new Point2D(obj.getCurrentPos().getX() - (gameRes.getWidth())/2 + deltaPosition.getWidth(), obj.getCurrentPos().getY() - gameRes.getHeight()/2 + deltaPosition.getHeight()));

				//Camera position should be at half of gameRes - (16,16), obj should be at 0,0
				System.out.println("CAMERA POS" + this.cameraController.getCamPosition().toString());
				System.out.println("PLAYER POS" + obj.getCurrentPos().toString());
				
				//HUD follows camera
				this.hud.setTranslateX(this.cameraController.getCamPosition().getX());
				this.hud.setTranslateY(this.cameraController.getCamPosition().getY());
				i++;
		    }
		    
		    if (e.getCode() == KeyCode.ENTER) {
		    	
		    	double scaleFactor = 0.8;
		    	
		    	this.hud.setScaleX(scaleFactor);
		    	this.hud.setScaleY(scaleFactor);
		    	this.camera.setScaleX(scaleFactor);
		    	this.camera.setScaleY(scaleFactor);
				this.camera.setLayoutX(((1 - scaleFactor) * 0.5 * gameRes.getWidth()));
		        this.camera.setLayoutY(((1 - scaleFactor) * 0.5 * gameRes.getHeight()));
				
			}
		});
	}
}
