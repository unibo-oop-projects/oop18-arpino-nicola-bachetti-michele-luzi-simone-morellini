package tmw.model.item.consumable;

/**
 * List of the different type of consumable with their specific characteristics
 * 
 * @author luzzo
 */
public enum ConsumableItemType {
	
	/**
	 * adds 25% of life to the character and gives 10 points
	 */
	LACTOSE_FREE_MILK("Lactose-free milk", "Restores 25% of the life", 0.25, 10),

	/**
	 * adds 50% of life to the character and gives 20 points
	 */
	SKIMMED_MILK("Skimmed milk", "Restores 50% of the life", 0.50, 20),
	
	/**
	 * adds 100% of life to the character and gives 30 points
	 */
	WHOLE_MILK("Whole milk", "Restores 100% of the life", 1.0, 30);
	
	private String name;
	private String description;
	private double multiplier;
	private int points;
	
	private ConsumableItemType(final String name, final String description, final double multiplier, final int points) {
		this.name=name;
		this.description=description;
		this.multiplier=multiplier;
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
	
	public int getPoints() {
		return this.points;
	}
}
