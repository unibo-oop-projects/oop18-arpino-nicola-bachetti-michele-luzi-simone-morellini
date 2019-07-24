package tmw.model.audio;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.Optional;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaPlayer.Status;
import tmw.common.GameStatesList;

/**
 * AudioMaster implementation class.
 * 
 * @author  Nicola Arpino
 * @version 1.3
 */

public class AudioMasterImpl implements AudioMaster, Observer, Runnable{
	
	private static double MINVOLUME = 0.02;
	private static double MAXVOLUME = 2.00;
	private boolean init = false;
	private static Optional<MediaPlayer> player;
	private Optional<Double> currentVolume;
	private Media defaultTune = new Media(getClass().getClassLoader().getResource("audio/menu.mp3").toExternalForm());
	private List<AudioClip> currentSFX = new ArrayList<AudioClip>();
	
	public AudioMasterImpl() {
		if(!init) {
			initialize();
		}
	}
	
	@Override
	public void initialize() {	
		
		this.currentVolume = Optional.of(MINVOLUME);
		this.playBackMusic(AudioTracks.MAINMENU_TRACK);
		this.setVoulme(MINVOLUME);
		player.get().setCycleCount(MediaPlayer.INDEFINITE);
		player.get().play();
	}
	
	@Override
	public void setVoulme(double value) {
		
		if(!(value < MINVOLUME || value > MAXVOLUME)) {
			this.currentVolume = Optional.ofNullable(value);
			player.get().setVolume(value);
		}
	}

	@Override
	public void stopPlaying() {
		
		if(player.isPresent()) {
			if(!currentSFX.isEmpty()) {
				currentSFX.forEach(e -> e.stop());
			}
			player.get().stop();
		}
	}

	@Override
	public void pauseAll() {
		
		if(player.isPresent()) {
			if(!currentSFX.isEmpty()) {
				currentSFX.forEach(e -> e.stop());
			}
			player.get().pause();
		}
	}

	@Override
	public void update(Observable o, Object arg) {
		
		this.stopPlaying();
		
		//TODO read new track to play from observed class
		//this.playBackMusic();
	}

	@Override
	public void resumePlaying() {
		
		if(player.isPresent()) {
			player.get().play();
		}
	}

	@Override
	public void playSFX(AudioSfx sound) {
		 new AudioClip(sound.getPath()).play(currentVolume.get());
	}

	@Override
	public void run() {

		initialize();
		this.init = true;
	}

	@Override
	public void playBackMusic(AudioTracks track) {
		player = Optional.of(new MediaPlayer(new Media(track.getPath())));
		player.get().play();
	}

	@Override
	public boolean isPlaying() {
		if(player.isPresent()) {
			return player.get().getStatus() == Status.PLAYING ? true : false;
		}
		return false;
	}

	@Override
	public void mutePlayer() {
			player.get().setMute(true);
	}

	@Override
	public void unMute() {
		if(player.isPresent()) {
			if (player.get().isMute()) {
				player.get().setMute(false);
			}
		}
	}

	@Override
	public MediaPlayer getPlayer() {
		return player.orElse(null);
	}

}
