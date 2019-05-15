package view;

import javafx.scene.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.*;

public class MainViewImpl implements MainView{
	
	private Stage mainStage;
	
	private final Image icon = new Image("pandistelle_down.png");
	private Group root = new Group();
	private Scene myscene = new Scene(root);
	private Canvas canvas = new Canvas(200, 200);
	private GraphicsContext gc;
	private int i = 0;
	
	public MainViewImpl(Stage anyStage) {
		this.mainStage = anyStage;
		mainStage.setScene(myscene);
		mainStage.setTitle("TheMilkWay");
		root.getChildren().add(canvas);
		gc = canvas.getGraphicsContext2D();
		gc.drawImage(icon, 0, 0);
		this.display(mainStage);
	}

	@Override
	public void display(Stage anyStage) {
		anyStage.show();
	}

	@Override
	public void render() {
		System.out.println("Rendred!");
		gc.drawImage(icon, i, i);
		this.i++;
		//mainStage.show();
	}

	@Override
	public void run() {
		this.render();	
	}

}
