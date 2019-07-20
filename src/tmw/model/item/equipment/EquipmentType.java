package tmw.model.item.equipment;

/**
 * list of the different type of equipment
 * 
 * @author luzzo
 */
public enum EquipmentType {

	/**
	 * increase the damage by a factor 1.5 for 30 seconds
	 */
	COFFEE("Coffee", "Increase the damage by a factor 1.5", 1.5, 30),
	
	/**
	 * increase the damage by a factor 2 for 30 seconds
	 */
	CHOCOLATE("Chocolate", "Increase the damage by a factor 2", 2.0, 30);
	
	private String name;
	private String description;
	private double multiplier;
	private int duration;
	
	private EquipmentType(final String name, final String description, final double multiplier, final int duration) {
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
