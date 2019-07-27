package tmw.controller;

import tmw.model.audio.AudioMaster;
import tmw.model.audio.AudioMasterImpl;

public class AudioControllerImpl implements AudioController{
	
	private static AudioMasterImpl audioMaster;
	
	public AudioControllerImpl() {
		audioMaster = new AudioMasterImpl();
		audioMaster.setVoulme(0.5);
	}

	@Override
	public AudioMasterImpl getAudio() {
		return audioMaster;
	}

}
