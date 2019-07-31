package tmw.view;

import java.io.File;

import javafx.application.Platform;

import javafx.event.EventHandler;
import javafx.geometry.Dimension2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import javafx.stage.*;


public class MainViewImpl implements MainView{ 
	
	private final Stage mainStage;
	private final Group root;
	private final Scene scene;
	private final Canvas canvas;
	private final GraphicsContext gc;
	private final Camera camera;
	private final Dimension2D gameRes;
	
	
	public MainViewImpl(final Stage anyStage, Dimension2D gameViewRes) {
		
		this.root = new Group();
		this.camera = new ParallelCamera();
		this.scene = new Scene(root);
		this.mainStage = anyStage;
		this.gameRes = gameViewRes;
		this.canvas = new Canvas(this.gameRes.getWidth(), this.gameRes.getHeight());
	    this.gc = canvas.getGraphicsContext2D();
	    mainStage.show();
		mainStage.setOnCloseRequest(new EventHandler<WindowEvent>() {
			@Override
			public void handle(WindowEvent event) {
				Platform.exit();	
			}
		});
	}


	@Override
	public Stage getStage() {
		return this.mainStage;
	}

	@Override
	public void render(Image objImage, Rectangle box) {
		
		this.gc.drawImage(objImage, box.getX(), box.getY());
	}


	@Override
	public void exit() {
		Platform.exit();
	}

}
