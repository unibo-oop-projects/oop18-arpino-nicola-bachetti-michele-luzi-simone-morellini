package tmw.controller.menu;

/**
 * Class that stores options.
 *
 */
public class OptionsSettings {

    private double volume;
    private boolean isMute = false;
    private boolean isFullScreen = false;
    private boolean isDisable = false;
    private String resolution;

    /**
     * Public constructor.
     * 
     * @param volume       volume
     * @param isMute       true if is mute, false otherwise
     * @param isFullScreen true if is in fullScreen, false otherwise
     * @param isDisable    true if volume slider is disable, false otherwise
     */
    public OptionsSettings(final double volume, final boolean isMute, final boolean isFullScreen,
            final boolean isDisable, final String resolution) {
        this.volume = volume;
        this.isMute = isMute;
        this.isFullScreen = isFullScreen;
        this.isDisable = isDisable;
        this.resolution = resolution;

    }

    /**
     * Getter for the volume value.
     * 
     * @return volume
     */
    public double getVolume() {
        return this.volume;
    }

    /**
     * Getter for mute state.
     * 
     * @return true if is mute
     */
    public boolean isMute() {
        return this.isMute;
    }

    /**
     * Getter for fullScreen state.
     * 
     * @return true if full screen
     */
    public boolean isFullScreen() {
        return this.isFullScreen;
    }

    /**
     * Getter for the slider's state.
     * 
     * @return true if the slider is disabled
     */
    public boolean isDisable() {
        return this.isDisable;
    }

    /**
     * Setter for game volume.
     * 
     * @param volume the volume
     */
    public void setVolume(final double volume) {
        this.volume = volume;
    }

    /**
     * Setter for mute Option.
     * 
     * @param value true if mute, false otherwise
     */
    public void setMute(final boolean value) {
        this.isMute = value;
    }

    /**
     * Setter for full screen option.
     * 
     * @param value value true if is fullScreen, false otherwise
     */
    public void setFullScreen(final boolean value) {
        this.isFullScreen = value;
    }

    /**
     * Setter for disable the slider.
     * 
     * @param value true if is disable, false otherwise
     */
    public void setDisable(final boolean value) {
        this.isDisable = value;
    }

    /**
     * Getter for the resolution.
     * 
     * @return resolution in the format "width + x + height"
     */
    public String getResolution() {
        return this.resolution;
    }
}
