package tmw.core;

/**
 * This class is the audioEngine interface that allows 
 * to play music/tunes according to situations.
 * 
 * @author  Nicola Arpino
 * @version 1.1
 */

public interface AudioMaster {
	
	void initialize();
	
	void setVoulme(double value);
	
	void stopPlaying();
	
	void pauseAll();
	
}
