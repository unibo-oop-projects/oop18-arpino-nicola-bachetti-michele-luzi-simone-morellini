package tmw.view;

import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.scene.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.*;
import tmw.common.GameStatesList;
import tmw.controller.GameSceneSelector;
import tmw.controller.GameSceneSelectorImpl;

public class MainViewImpl implements MainView{
	
	//IN TESTING 
	
	private Stage mainStage;
	
	private final Image icon = new Image("pandistelle_down.png");
	private Group root = new Group();
	private Scene myscene = new Scene(root);
	private Canvas canvas = new Canvas(800, 600);
	private GraphicsContext gc;
	private int i = 0;
	
	private GameSceneSelector selector = new GameSceneSelectorImpl(this);
	private Camera camera = new CameraImpl();
	
	
	public MainViewImpl(Stage anyStage) {
		this.mainStage = anyStage;
		mainStage.setScene(myscene);
		mainStage.setTitle("TheMilkWay");
		root.getChildren().add(canvas);
		gc = canvas.getGraphicsContext2D();
		gc.drawImage(icon, 0, 0);
		this.display(mainStage);
		mainStage.setOnCloseRequest(new EventHandler<WindowEvent>() {
			@Override
			public void handle(WindowEvent event) {
				Platform.exit();	
			}
		});
	}

	@Override
	public void display(Stage anyStage) {
		anyStage.show();
	}

	@Override
	public void render() {
		this.i++;
		gc.setFill(Color.WHITE);
		gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
		gc.drawImage(icon, i/2, i/2);

	}

	@Override
	public void switchScene() {
		selector.changeScene(GameStatesList.MAINMENU);
		this.display(mainStage);
	}
	
	public Stage getStage() {	
		return mainStage;	
	}

}
