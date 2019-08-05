package tmw.controller.game;

public interface GameController extends Runnable {
	
	void stop();
	
	void start();
	
	void waitForNextFrame(long current);
}
