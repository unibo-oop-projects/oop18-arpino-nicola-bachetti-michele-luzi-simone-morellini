package tmw.model.audio;

public enum AudioTracks {
	
	/**
     *  MainMenu track
     */
    MAINMENU_TRACK("res/audio/menu.mp3"),
	
	TUTORIAL_TRACK("");
	
	private final String path;
	
	private AudioTracks(final String path) {
		this.path = path;
	}
	
	public String getPath() {
		return this.path;
	}
}
