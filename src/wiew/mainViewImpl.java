package wiew;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class mainViewImpl implements mainView{
	
	private Stage mainStage;
	
	private FlowPane root = new FlowPane(10,10);
	private Scene myscene = new Scene(root,300,100);
	
	public mainViewImpl(Stage anyStage) {
		this.mainStage = anyStage;
		mainStage.setScene(myscene);
		mainStage.setTitle("TheMilkWay");
		this.display(anyStage);
	}

	@Override
	public void display(Stage anyStage) {
		anyStage.show();
	}

}
