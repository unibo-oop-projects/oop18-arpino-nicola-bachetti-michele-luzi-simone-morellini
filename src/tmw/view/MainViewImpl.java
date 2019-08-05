package tmw.view;

import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.geometry.Dimension2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.stage.*;
import tmw.common.EntityDirection;
import tmw.model.GameEntity;
import tmw.model.entities.AbbraccioEntityImpl;
import tmw.model.entities.MilkEntity;
import tmw.model.entities.StelleEntityImpl;


public class MainViewImpl implements MainView{ 
	
	private final Stage mainStage;
	private final Canvas canvas;
	private final GraphicsContext gc;
	private final Dimension2D gameRes;
	
	public MainViewImpl(final Stage anyStage, Dimension2D gameViewRes) {
		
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
	public void render(Image objImage, Rectangle2D box) {
		
		this.gc.drawImage(objImage, box.getMinX(), box.getMaxY());
	}


	@Override
	public void exit() {
		Platform.exit();
	}
	
	private int IndexOfImage(EntityDirection direction) {
		switch(direction) {
			case GOING_DOWN: return 0;
			case GOING_LEFT: return 1;
			case GOING_UP: return 2;
			case GOING_RIGHT: return 3;
			default: return 0;
		}
	}


	@Override
	public void render(GameEntity entity, EntityDirection direction, Rectangle2D boundary) {
		if(entity instanceof MilkEntity) {
			this.render(utilities.ImageUtility.getMilkImages().get(this.IndexOfImage(direction)), boundary);
		}
		
		if(entity instanceof AbbraccioEntityImpl) {
			this.render(utilities.ImageUtility.getAbbraccioImages().get(this.IndexOfImage(direction)), boundary);
		}
		
		if(entity instanceof StelleEntityImpl) {
			this.render(utilities.ImageUtility.getStelleImages().get(this.IndexOfImage(direction)), boundary);
		}
		
	}


	@Override
	public Canvas getCanvas() {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public Dimension2D getGameResolution() {
		// TODO Auto-generated method stub
		return null;
	}

}
