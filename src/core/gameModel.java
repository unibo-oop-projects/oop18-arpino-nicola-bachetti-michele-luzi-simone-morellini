package core;

public interface gameModel {
	
	/**
	 * Interface for the game model, defines how entities are stored and deleted.
	 */
	void input();
	
	void update(long elapsed);
	
	void render();
	
}
