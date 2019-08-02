package tmw.view;

import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.geometry.Dimension2D;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import javafx.stage.*;


public class MainViewImpl implements MainView{ 
	
	private final Stage mainStage;
	private final Canvas canvas;
	private final GraphicsContext gc;
	private final Dimension2D gameResolution;
	
	public MainViewImpl(final Stage anyStage, Dimension2D gameViewRes) {
		
		this.mainStage = anyStage;
		this.gameResolution = gameViewRes;
		this.canvas = new Canvas(this.gameResolution.getWidth(), this.gameResolution.getHeight());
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
	public void render(Image objImage, Rectangle box) {
		
		this.gc.drawImage(objImage, box.getX(), box.getY());
	}


	@Override
	public void exit() {
		Platform.exit();
	}

	@Override
	public Canvas getCanvas() {
		return this.canvas;
	}
	
	@Override
	public Stage getStage() {
		return this.mainStage;
	}


	@Override
	public Dimension2D getGameResolution() {
		return this.gameResolution;
	}

}
