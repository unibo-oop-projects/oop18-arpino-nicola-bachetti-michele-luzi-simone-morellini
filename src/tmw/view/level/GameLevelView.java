package tmw.view.level;

import javafx.scene.Scene;
import javafx.scene.image.Image;
import tmw.controller.camera.CameraController;

public interface GameLevelView {
	
	CameraController getCameraContoller();
	
	Scene getLevelScene();
}
