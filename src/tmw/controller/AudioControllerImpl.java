package tmw.controller;

import java.util.Observable;

import javafx.scene.control.CheckBox;
import javafx.scene.control.Slider;
import tmw.model.audio.AudioMasterImpl;
import tmw.model.audio.AudioTracks;

public class AudioControllerImpl implements AudioController{
	
	private static AudioMasterImpl audioMaster;
	private static final double DEFAULT_VALUE = 0.5;
	private double prevVolumeValue = DEFAULT_VALUE;
	private boolean isMute = false;
	
	public AudioControllerImpl() {
		audioMaster = new AudioMasterImpl();
		audioMaster.setVoulme(DEFAULT_VALUE);
	}

	@Override
	public AudioMasterImpl getAudio() {
		return audioMaster;
	}

	@Override
	public void muteVolume(CheckBox box, Slider slider) {
		if(box.isSelected()) {
			audioMaster.mutePlayer();
			prevVolumeValue = slider.getValue();
			slider.setValue(0.0);
			isMute = true;
		}else {
			audioMaster.unMute();
			if(isMute) {
				slider.setValue(prevVolumeValue);
				isMute = false;
			}
		}
		
	}

	@Override
	public void setVolume(double value) {
		audioMaster.setVoulme(value);
	}

	@Override
	public void setBackgroudMusic(AudioTracks track) {
		audioMaster.playBackMusic(track);
		
	}

	@Override
	public void update(Observable o, Object arg) {
		// TODO Auto-generated method stub
		
	}
	
}
