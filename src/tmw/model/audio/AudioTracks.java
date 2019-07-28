package tmw.model.audio;

import java.io.File;

public enum AudioTracks {
	
	/**
     *  MainMenu track
     */
    MAINMENU_TRACK("menu.mp3"),
	
	TUTORIAL_TRACK(""),
	
	LEVEL_TRACK("shark.mp3");
	
	private final String name;
	
	private AudioTracks(final String name) {
		this.name = name;
	}
	
	public String getPath() {
		return this.getClass().getClassLoader().getResource("audio"+File.separator + name).toString();
	}
}
