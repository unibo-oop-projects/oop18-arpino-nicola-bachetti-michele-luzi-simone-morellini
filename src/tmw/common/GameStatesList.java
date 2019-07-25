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

	TUTORIAL(TUTORIAL_TRACK),
	
	/**
	 * Option state
	 */
	OPTION(MAINMENU_TRACK),
	
	/**
	 * Level chose state
	 */
	LEVEL(MAINMENU_TRACK),
	
	
	LEVEL1(MAINMENU_TRACK),
	
	
	LEVEL2(MAINMENU_TRACK),
	
	
	LEVELBOSS(MAINMENU_TRACK);
	
	private final AudioTracks trak;
	
	private GameStatesList(final AudioTracks track) {
		this.trak = track;
	}
	
	public AudioTracks getTrack() {
		return this.trak;
	}
}
