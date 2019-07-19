package tmw.core;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * This class is the audioEngine that allows to play music/tunes according to situations.
 * Is based on JavaFx media core, so uses both Media and AudioClip. Basically it provides
 * methods for play/stop music/sounds in reaction to user's commands and GameModel notifications.
 * 
 * @author  Nicola Arpino
 * @version 1.1
 */

public class AudioMasterImpl  implements AudioMaster, Runnable, Observer{
	
	//now just plays "test". 
	//TODO: use in the right way the observer pattern
	//		-create a track list
	//		-reproduce sounds in reation with "current level" /"game state"
	
	private static double MINVOLUME = 0.1;
	private Media test = new Media(new File("res/audio/test.mp3").toURI().toString());
	private static List<MediaPlayer> players = new ArrayList<MediaPlayer>();
	
	public void run() {
		
		if(!players.isEmpty()) {
			players.stream()
							.forEach(e -> e.play());
		}
		
		this.setVoulme(MINVOLUME);
	}
	
	public AudioMasterImpl() {
	
		players.add(new MediaPlayer(test));
		
		Thread audioThread = new Thread(this);
		audioThread.start();
	}
	

	@Override
	public void initialize() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setVoulme(double value) {
		
		if(!players.isEmpty()) {
			players.stream()
							.forEach(e -> e.setVolume(value));
		}
		
	}

	@Override
	public void stopPlaying() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void pauseAll() {
		
	}

	@Override
	public void update(Observable o, Object arg) {
		// TODO Auto-generated method stub
		
	}
		
}
