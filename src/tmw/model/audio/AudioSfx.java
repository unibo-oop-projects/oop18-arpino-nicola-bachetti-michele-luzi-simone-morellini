package tmw.model.audio;

public enum AudioSfx {
	
	ITEMPICK(""),
	
	ENEMY_KILLED(""),
	
	OBSTACLE_DESTROYED(""),
	
	/**
     *  Basic hit sound
     */
    BULLET_HIT("file:res/sfx/hit.mp3"),
	
	/**
     *  
     */
    PLAYER_DEATH(""),
	
	/**
	 * Shoot sound.
	 */
	SHOOT("file:res/sfx/hit.mp3");
	
	
	private final String path;
	
	private AudioSfx (final String path) {
		this.path = path;
	}
	
	public String getPath() {
		return this.path;
	}

}
