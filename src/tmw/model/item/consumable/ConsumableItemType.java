package tmw.model.item.consumable;

/**
 * list of the different type of consumable
 * 
 * @author luzzo
 */
public enum ConsumableItemType {
	
	/**
	 * adds 25% of life to the character
	 */
	LACTOSE_FREE_MILK("Lactose-free milk", "Restores 25% of the life", 0.25),

	/**
	 * adds 50% of life to the character
	 */
	SKIMMED_MILK("Skimmed milk", "Restores 50% of the life", 0.50),
	
	/**
	 * adds 100% of life to the character
	 */
	WHOLE_MILK("Whole milk", "Restores 100% of the life", 1.0);
	
	private String name;
	private String description;
	private double multiplier;
	
	private ConsumableItemType(final String name, final String description, final double multiplier) {
		this.name=name;
		this.description=description;
		this.multiplier=multiplier;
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
}
