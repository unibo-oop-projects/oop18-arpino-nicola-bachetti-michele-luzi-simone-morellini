package tmw.controller;

import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import tmw.common.GameStatesList;
import tmw.model.GameModel;
import tmw.model.GameModelImpl;
import tmw.view.MainView;
import tmw.view.MainViewImpl;
import static tmw.common.GameStatesList.*;

public class GameStateSelectorImpl implements GameStateSelector{
	
	/**
	 * GameSceneSelector implementation class
	 * 
	 * @author  Nicola Arpino
	 * @version 1.1
	 */
	
	private static final GameStatesList DEFAULT_STATE = MAINMENU;
	private final MainView mainView;
	private final GameModel mainModel;
	private final GameStatesList CurrentGameState;
	
	/**
	 * 
	 * @param view mainView reference
	 * @param model mainModel reference
	 */
	public GameStateSelectorImpl(final MainView view, final GameModel model) {
		
		this.mainView = view;
		this.mainModel = model;
		this.CurrentGameState = DEFAULT_STATE;
	}
	
	@Override
	public void changeScene(final GameStatesList state) {
		
		//model.changeLevelInto(state)	
	}

	@Override
	public GameStatesList getCurrentGameState() {
		return this.CurrentGameState;
	};
	
}
