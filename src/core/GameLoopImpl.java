package core;

import javafx.application.*;
import view.MainView;

public class GameLoopImpl implements Runnable, GameLoop {
	
	private long period = 20;
	private MainView view;
	
	public GameLoopImpl(MainView view) {
		this.view = view;
	}
	
	@Override
	public void startLoop() {
		
		long last = System.currentTimeMillis();
		while(true) {
			
			System.out.println("Loop running!");
			long current = System.currentTimeMillis();
			long elapsed = current - last;
			//processInput();
			//update(elapsed);
			Platform.runLater(view);
			waitForNextFrame(current);
			last = current;
		}
	}

	@Override
	public void waitForNextFrame(long current) {
		long dt = System.currentTimeMillis() - current;
		if ( dt < period) {
			try {
				Thread.sleep(period - dt);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	@Override
	public void run() {
		this.startLoop();
	}

}
