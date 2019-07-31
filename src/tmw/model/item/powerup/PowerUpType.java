package tmw.model.item.powerup;

/**
 * List of the different type of power-up with their specific characteristics
 * 
 * @author luzzo
 */
public enum PowerUpType {

	/**
	 * increases the frequency of bullets of 50% for 30 seconds and gives 50 points
	 */
	WHITE_SUGAR("White sugar", "Increases the frequency of bullets", 1.5, 30, 50),
	
	/**
	 * increases the speed of the character of 50% for 30 seconds and gives 50 points
	 */
	SUGAR_CANE("Sugar cane", "Increases the speed of the character", 1.5, 30, 50);
	
	private String name;
	private String description;
	private double multiplier;
	private int duration;
	private int points;
	
	private PowerUpType(final String name, final String description, final double multiplier, final int duration, final int points) {
		this.name=name;
		this.description=description;
		this.multiplier=multiplier;
		this.duration=duration;
		this.points=points;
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
	
	public int getPoints() {
		return this.points;
	}
}
