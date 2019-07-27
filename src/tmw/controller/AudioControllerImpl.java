package tmw.controller;

import tmw.model.audio.AudioMasterImpl;

public class AudioControllerImpl implements AudioController{
	
	private static AudioMasterImpl audioMaster;
	
	public AudioControllerImpl() {
		audioMaster = new AudioMasterImpl();
	}

	@Override
	public AudioMasterImpl getAudio() {
		return audioMaster;
	}

}
