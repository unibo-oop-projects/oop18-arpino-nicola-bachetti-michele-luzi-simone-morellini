package tmw.model.audio;

public enum AudioSfx {
	
	ITEMPICK(""),
	
	ENEMY_KILLED(""),
	
	OBSTACLE_DESTROYED(""),
	
	/**
     *  Basic hit sound
     */
    BULLET_HIT("file:res/audio/menu.mp3"),
	
	/**
     *  
     */
    PLAYER_DEATH("");
	
	
	private final String path;
	
	private AudioSfx (final String path) {
		this.path = path;
	}
	
	public String getPath() {
		return this.path;
	}

}
