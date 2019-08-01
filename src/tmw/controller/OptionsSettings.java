package tmw.controller;

public class OptionsSettings {
	
	private double volume;
	private boolean isMute = false;
	private boolean isFullScreen = false;
	private boolean isDisable = false;
	
	public OptionsSettings(final double volume, final boolean isMute, final boolean isFullScreen, final boolean isDisable) {
		this.volume = volume;
		this.isMute = isMute;
		this.isFullScreen = isFullScreen;
		this.isDisable = isDisable;
		
	}
	
	public double getVolume() {
		return this.volume;
	}
	
	public boolean isMute() {
		return this.isMute;
	}
	
	public boolean isFullScreen() {
		return this.isFullScreen;
	}
	
	public boolean isDisable() {
		return this.isDisable;
	}

}
