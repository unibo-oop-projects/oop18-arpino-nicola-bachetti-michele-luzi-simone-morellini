package tmw.model.audio;

public enum AudioSfx {
	
	/**
     *  Basic hit sound
     */
    HIT("file:res/audio/menu.mp3"),
	
	/**
     *  Death sound
     */
    DEATH("");
	
	
	private final String path;
	
	private AudioSfx (final String path) {
		this.path = path;
	}
	
	public String getPath() {
		return this.path;
	}

}
