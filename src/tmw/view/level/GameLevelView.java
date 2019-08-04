package tmw.view.level;

import javafx.scene.Camera;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import tmw.controller.hud.HudController;

public interface GameLevelView {
	
	Camera getCamera();
	
	Parent getHud();
	
	Scene getLevelScene();
}
