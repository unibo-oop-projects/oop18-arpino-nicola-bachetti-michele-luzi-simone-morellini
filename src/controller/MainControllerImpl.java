package controller;


import core.GameLoop;
import core.GameLoopImpl;
import view.MainView;

public class MainControllerImpl implements MainController{

	
	private MainView view;
	private GameLoop mainLoop;
	
	@Override
	public void startGame(MainView view) {
		this.view = view;
		this.mainLoop = new GameLoopImpl(view);
		Thread th = new Thread(mainLoop); ///THREAD LOOP 
		th.start();
	}

}
