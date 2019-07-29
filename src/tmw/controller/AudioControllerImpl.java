package tmw.controller;

import tmw.model.audio.AudioMasterImpl;
import tmw.model.audio.AudioTracks;

public class AudioControllerImpl implements AudioController{
	
	private static AudioMasterImpl audioMaster;
	private static final double DEFAULT_VALUE = 0.5;
	
	public AudioControllerImpl() {
		audioMaster = new AudioMasterImpl();
	}

	@Override
	public AudioMasterImpl getAudio() {
		return audioMaster;
	}

	@Override
	public void muteVolume(final boolean bool) {
		if(bool) {
			audioMaster.mutePlayer();
		}else {
			audioMaster.unMute();
		}
		
	}

	@Override
	public void setVolume(final double value) {
		audioMaster.setVoulme(value);
	}

	@Override
	public void setBackgroudMusic(final AudioTracks track) {
		audioMaster.playBackMusic(track);
		
	}

	@Override
	public double getDefaultVolume() {
		return DEFAULT_VALUE;
	}

	
	
	

}
