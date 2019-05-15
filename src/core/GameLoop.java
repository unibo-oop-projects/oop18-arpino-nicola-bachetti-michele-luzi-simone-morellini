package core;

public interface GameLoop extends Runnable {
	
	void startLoop();
	
	void waitForNextFrame(long current);
}
