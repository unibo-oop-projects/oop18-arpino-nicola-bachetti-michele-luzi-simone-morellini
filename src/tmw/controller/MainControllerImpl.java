package tmw.controller;

import java.util.Optional;
import tmw.common.GameStatesList;
import tmw.view.MainView;

public class MainControllerImpl implements MainController {
	
	private final MainView view;
	private final GameStateSelector selector ;
	private Optional<GameControllerImpl> optionalGame = Optional.empty();
	
	public MainControllerImpl(MainView view, GameStateSelector selector) {
		this.view = view;
		this.selector = selector;
	}

	@Override
	public void gotoLevel() {
		selector.changeScene(GameStatesList.LEVEL);
		
	}

	@Override
	public void gotoMenu() {
		stopGame();
		selector.changeScene(GameStatesList.MAINMENU);
		
	}

	@Override
	public void gotoGameOver() {
		// TODO Auto-generated method stub
		
	}


	private void stopGame() {
		if (optionalGame.isPresent()) {
			optionalGame.get().stopGame();
			optionalGame = Optional.empty();
		}
	}

	@Override
	public void gotoGame() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void gotoNextLevel() {
		// TODO Auto-generated method stub
		
	}

}
