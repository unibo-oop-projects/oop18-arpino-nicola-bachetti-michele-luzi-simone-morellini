package tmw.test.audio;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import javafx.embed.swing.JFXPanel;
import javafx.scene.media.MediaPlayer.Status;
import tmw.model.audio.AudioMaster;
import tmw.model.audio.AudioMasterImpl;
import tmw.model.audio.AudioSfx;
import tmw.model.audio.AudioTracks;

public class TestAudio {

	@Test
	public void testAudioCommands() {
		
		//this because javafx thread must start and initialize toolkit
		final JFXPanel fxPanel = new JFXPanel();
		
		AudioMaster audio = new AudioMasterImpl();
		
		assertFalse(audio.isPlaying());
		audio.stopPlaying();
		assertTrue(!audio.isPlaying());
		audio.playBackMusic(AudioTracks.MAINMENU_TRACK);
		assertTrue(audio.getPlayer().getStatus() != Status.STOPPED);
		audio.playSFX(AudioSfx.BULLET_HIT);
		audio.mutePlayer();
		assertTrue(audio.getPlayer().isMute());
	}
}
