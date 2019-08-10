package theMilkWay;

import java.awt.Dimension;
import java.awt.Toolkit;

import javafx.application.Application;
import javafx.geometry.Dimension2D;
import javafx.stage.Stage;
import tmw.controller.MainControllerImpl;
import tmw.view.MainViewImpl;

public class TheMilkWay extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {

        // utilities.ImageUtility.getAbbraccioImages().stream().forEach(x ->
        // System.out.println(x.toString()));

        // devAle
        
//        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
//        double width = screenSize.getWidth();
//        double height = screenSize.getHeight();
        final MainViewImpl view = new MainViewImpl(primaryStage, new Dimension2D(800, 600));
        new MainControllerImpl(view).init();

//		//devNicola
//		final TestViewCamera view = new TestViewCamera(primaryStage, new Dimension2D(800, 600));

    }

}
