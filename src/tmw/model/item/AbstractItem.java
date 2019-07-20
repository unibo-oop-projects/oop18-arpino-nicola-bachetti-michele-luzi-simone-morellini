package tmw.model.item;

/**
 * Abstract class to implements the features and methods common to all types of item
 * 
 * @author luzzo
 */
public abstract class AbstractItem implements Item{

	private final String name;
	private final String description;
	
	/**
	 * 
	 * @param name	Name of the item
	 * @param description	Description of the item
	 */
	public AbstractItem(final String name, final String description) {
		this.name=name;
		this.description=description;
	}
	
	@Override
	public String getName() {
		return this.name;
	}
	
	@Override
	public String getDescription() {
		return this.description;
	}
	
	@Override
	public boolean isTemporary() {
		return this instanceof TemporaryItem;
	}
}
