package tmw.model.audio;

/**
 * Audio effects (SFX) container. Here there are all sound effects to use in game.
 * 
 */
public enum AudioSfx {

    /**
     * Sound for item picking.
     */
    ITEMPICK(""),

    /**
     * Sound for enemy death.
     */
    ENEMY_KILLED(""),

    /**
     * Sound effect for destroyed obstacle.
     */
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
     * Getter for audio effects path.
     * 
     * @return path in string form
     */
    public String getPath() {
        return this.path;
    }

}
