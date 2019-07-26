package tmw.controller;



import javafx.scene.Scene;
import tmw.common.GameStatesList;
import tmw.view.MainView;
import tmw.view.menu.MenuView;
import tmw.view.menu.OptionView;
import tmw.view.menu.SelectLevelView;

import static tmw.common.GameStatesList.*;

import java.io.IOException;

public class GameStateSelectorImpl implements GameStateSelector{
	
	/**
	 * GameSceneSelector implementation class
	 * 
	 * @author  Nicola Arpino
	 * @version 1.1
	 */
	
	private static final GameStatesList DEFAULT_STATE = MAINMENU;

	//private final MainView mainView;
	//private final GameModel mainModel;
	private GameStatesList CurrentGameState;
	private Scene scene;
	private final StageController stageController;
	
	/**
	 * 
	 * @param view mainView reference
	 * @param model mainModel reference
	 */

	public GameStateSelectorImpl(final MainView view/*, final GameModel model*/) {
		
		//this.mainView = view;
		//this.mainModel = model;
		this.CurrentGameState = MAINMENU;
		stageController = new StageControllerImpl(view.getStage());
	}
	
	@Override
	public void changeScene(final GameStatesList state) {
		

		switch (state) {
		case MAINMENU:{
//			 try {
//				MenuView menuView = new MenuView();
//				this.scene = menuView.getScene();
//			} catch (IOException e) {
//				e.printStackTrace(); // da rivedere 
//			}
			this.CurrentGameState = GameStatesList.MAINMENU;
		}
			break;

		case TUTORIAL:{
			
			this.CurrentGameState = GameStatesList.TUTORIAL;
		}
		
		case OPTION:{
//			try {
//				OptionView option = new OptionView();
//				this.scene = option.getScene();
//			} catch (IOException e) {
//				e.printStackTrace(); // da rivedere 
//			}
			this.CurrentGameState = GameStatesList.OPTION;
		}
		case LEVEL:{
//			try {
//				SelectLevelView level = new SelectLevelView();
//				this.scene = level.getScene();
//			} catch (IOException e) {
//				e.printStackTrace(); // da rivedere 
//			}
		}
		case LEVEL1:{
			//finding the right view about level1
		}
		case LEVEL2:{
			//finding the right view about level1
		}
		case LEVELBOSS:{
			//finding the right view about level1
		}
		default:
			break;
		}
		//model.changeLevelInto(state);
		stageController.setScene(scene);
	}

	@Override
	public GameStatesList getCurrentGameState() {
		return this.CurrentGameState;
	}

	@Override
	public Scene getScene() {
		return this.scene;
	};
	
}
