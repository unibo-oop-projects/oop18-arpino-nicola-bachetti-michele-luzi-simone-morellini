package tmw.model.audio;

import java.io.File;
/**
 * In there are stored game audio tracks.
 * 
 */
public enum AudioTracks {

    /**
     * MainMenu track.
     */
    MAINMENU_TRACK("menu.mp3"),

    TUTORIAL_TRACK("Old Town Road.mp3"),

    SELECT_LEVEL_TRACK("shark.mp3"),

    LEVELS_TRACK("Old Town Road.mp3"),

    BOSS_TRACK("");

    private final String name;

    AudioTracks(final String name) {
        this.name = name;
    }
    
    /**
     * Path builder. Generate a path for audio tracks.
     * 
     * @return path in string form
     */
    public String getPath() {
        return this.getClass().getClassLoader().getResource("audio" + File.separator + name).toString();
    }
}
