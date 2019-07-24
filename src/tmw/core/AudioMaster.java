package tmw.core;

import tmw.common.AudioSfx;
import tmw.common.AudioTracks;

/**
 * This class is the audioEngine that allows to play music/tunes according to situations.
 * Is based on JavaFx media core, so uses both Media and AudioClip. Basically it provides
 * methods for play/stop both music/sounds in reaction to user's commands and GameModel 
 * notifications.
 * 
 * @author  Nicola Arpino
 * @version 1.2
 */

public interface AudioMaster {
	
	/**
	 * Initialize default audioMaster
	 */
	void initialize();
	
	/**
	 * Used to set the volume to a value
	 * 
	 * @param value	value to set
	 */
	void setVoulme(final double value);
	
	/**
	 * Stops all sounds/music 
	 */
	void stopPlaying();
	
	/**
	 * Pause all sounds/music
	 */
	void pauseAll();
	
	/**
	 * Resume all paused sounds/music
	 */
	void resumePlaying();
	
	/**
	 * Plays SFX sounds 
	 * 
	 * @param sound a sound to be played
	 */
	void playSFX(AudioSfx sound);
	
	/**
	 * Reproduces a background music
	 * 
	 * @param track track to be played
	 */
	void playBackMusic(AudioTracks track);
}
