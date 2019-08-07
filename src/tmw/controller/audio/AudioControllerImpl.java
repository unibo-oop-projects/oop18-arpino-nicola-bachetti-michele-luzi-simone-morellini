package tmw.controller.audio;

import java.util.Observable;
import tmw.model.audio.AudioMasterImpl;
import tmw.model.audio.AudioSfx;
import tmw.model.audio.AudioTracks;
import tmw.model.world.WorldEvents;

public class AudioControllerImpl implements AudioController{
	
	private static AudioMasterImpl audioMaster;
	private static final double DEFAULT_VALUE = 0.5;
	
	/**
	 * Public constructor 
	 */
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

	@Override
	public void update(Observable o, Object arg) {
		
		if(arg.equals(WorldEvents.BULLET_HIT)) {
			this.getAudio().playSFX(AudioSfx.BULLET_HIT);
		}
		
		if(arg.equals(WorldEvents.ITEMPICK)) {
			this.getAudio().playSFX(AudioSfx.ITEMPICK);
		}
		
		if(arg.equals(WorldEvents.ENEMY_KILLED)) {
			this.getAudio().playSFX(AudioSfx.ENEMY_KILLED);
		}
		
		if(arg.equals(WorldEvents.OBSTACLE_DESTROYED)) {
			this.getAudio().playSFX(AudioSfx.OBSTACLE_DESTROYED);
		}
		
		if(arg.equals(WorldEvents.PLAYER_DEATH)) {
			this.getAudio().playSFX(AudioSfx.PLAYER_DEATH);
		}
		
		if(arg.equals(WorldEvents.SHOOT)) {
			this.getAudio().playSFX(AudioSfx.SHOOT);
		}
		
	}
	
}
