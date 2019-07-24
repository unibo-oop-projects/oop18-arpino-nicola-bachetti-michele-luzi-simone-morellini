package tmw.model.item.powerup;

/**
 * list of the different type of power-up
 * 
 * @author luzzo
 */
public enum PowerUpType {

	/**
	 * increases the frequency of bullets of 50% for 30 seconds
	 */
	WHITE_SUGAR("White sugar", "Increases the frequency of bullets", 0.5, 30),
	
	/**
	 * increases the speed of the character
	 */
	SUGAR_CANE("Sugar cane", "Increases the speed of the character", 0.5, 30);
	
	private String name;
	private String description;
	private double multiplier;
	private int duration;
	
	private PowerUpType(final String name, final String description, final double multiplier, final int duration) {
		this.name=name;
		this.description=description;
		this.multiplier=multiplier;
		this.duration=duration;
	}
	
	public String getName() {
		return this.name;
	}
	
	public String getDescription() {
		return this.description;
	}
	
	public double getMultiplier() {
		return this.multiplier;
	}
	
	public int getDuration() {
		return this.duration;
	}
}
