package tmw.model.audio;

/**
 * Audio sfx container. Here there are all sound effects to use in game.
 */
public enum AudioSfx {

    ITEMPICK(""),

    ENEMY_KILLED(""),

    OBSTACLE_DESTROYED(""),

    /**
     * Basic bullet hit sound.
     */
    BULLET_HIT("file:res/sfx/hit.mp3"),

    /**
    *  Death player sound.
    */
    PLAYER_DEATH(""),

    /**
     * Shoot sound.
     */
    SHOOT("file:res/sfx/hit.mp3");

    private final String path;

    AudioSfx(final String path) {
        this.path = path;
    }

    /**
     * Getter for audio sfx path.
     * 
     * @return path in string form
     */
    public String getPath() {
        return this.path;
    }

}
