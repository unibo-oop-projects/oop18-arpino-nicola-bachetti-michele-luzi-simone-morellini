package tmw.controller;


import java.util.Observer;
import tmw.model.audio.AudioMasterImpl;
import tmw.model.audio.AudioTracks;

public interface AudioController extends Observer {
	
	AudioMasterImpl getAudio();
	
	void muteVolume(final boolean bool);
	
	void setVolume(final double value);
	
	void setBackgroudMusic(final AudioTracks track);
	
	double getDefaultVolume();

}
