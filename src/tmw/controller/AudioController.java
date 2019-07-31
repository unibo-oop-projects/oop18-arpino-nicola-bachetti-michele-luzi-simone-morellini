package tmw.controller;

import java.util.Observer;

import javafx.scene.control.CheckBox;
import javafx.scene.control.Slider;
import tmw.model.audio.AudioMasterImpl;
import tmw.model.audio.AudioTracks;

public interface AudioController extends Observer {
	
	AudioMasterImpl getAudio();
	
	void muteVolume(CheckBox box, Slider Slider);
	
	void setVolume(double value);
	
	void setBackgroudMusic(AudioTracks track);

}
