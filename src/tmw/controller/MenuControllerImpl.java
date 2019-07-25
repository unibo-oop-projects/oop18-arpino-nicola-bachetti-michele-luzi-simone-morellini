package tmw.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import tmw.common.GameStatesList;
import tmw.view.MainView;

public class MenuControllerImpl implements MenuController{
	
	private final GameStateSelector selector;
	private final MainController controller;
	private Scene scene;
	@FXML
	private JButton PlayButton;

	public MenuControllerImpl(GameStateSelectorImpl selector, MainController controller) {
		this.selector = selector;
		this.scene = selector.getScene();
		this.controller = controller;
		selector.changeScene(GameStatesList.MAINMENU);
	}
	
	void pressPlay() {
		PlayButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				controller.gotoLevel();
				
			}
		});
	}
}
