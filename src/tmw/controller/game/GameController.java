package tmw.controller.game;

public interface GameController {
	
	void stop();
	
	void start();
	
	void waitForNextFrame(long current);
}
