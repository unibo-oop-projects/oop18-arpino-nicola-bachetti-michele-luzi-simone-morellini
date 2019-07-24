package tmw.common;
import static tmw.model.audio.AudioTracks.*;

import tmw.model.audio.AudioTracks;

public enum GameStatesList {
	
	/**
     *  MainMenu state
     */
	MAINMENU(MAINMENU_TRACK), 
	
	/**
     *  Tutorial state
     */
	TUTORIAL(TUTORIAL_TRACK);
	
	private final AudioTracks trak;
	
	private GameStatesList(final AudioTracks track) {
		this.trak = track;
	}
	
	public AudioTracks getTrack() {
		return this.trak;
	}
}
