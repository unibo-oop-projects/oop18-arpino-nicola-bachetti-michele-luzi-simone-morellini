package tmw.core;

import java.io.File;
import java.nio.file.Paths;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * This class is the audioEngine that allows 
 * to play music/tunes according to situations.
 * 
 * @author  Nicola Arpino
 * @version 1.0
 */

public class AudioMasterImpl implements AudioMaster {
	
	private Media test = new Media(new File("res/audio/test.mp3").toURI().toString());
	private static MediaPlayer player;
	
	public AudioMasterImpl() {
	
		player = new MediaPlayer(test);
		player.play();
	}

	@Override
	public void initialize() {
		// TODO Auto-generated method stub
		
	}
		
}
