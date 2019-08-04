package tmw.controller.menu;

public class OptionsSettings {
	
	private double volume;
	private boolean isMute = false;
	private boolean isFullScreen = false;
	private boolean isDisable = false;
	
	/**
	 * Public constructor
	 * @param volume 
	 * @param isMute
	 * @param isFullScreen
	 * @param isDisable
	 */
	public OptionsSettings(final double volume, final boolean isMute, final boolean isFullScreen, final boolean isDisable) {
		this.volume = volume;
		this.isMute = isMute;
		this.isFullScreen = isFullScreen;
		this.isDisable = isDisable;
		
	}
	
	/**
	 * Getter for the volume value
	 * @return
	 */
	public double getVolume() {
		return this.volume;
	}
	
	/**
	 * Getter for mute state
	 * @return true if is mute
	 */
	public boolean isMute() {
		return this.isMute;
	}
	
	/**
	 * Getter for fullScreen state
	 * @return true if full screen
	 */
	public boolean isFullScreen() {
		return this.isFullScreen;
	}
	
	/**
	 * Getter for the slider's state
	 * @return true if the slider is disabled 
	 */
	public boolean isDisable() {
		return this.isDisable;
	}

}
