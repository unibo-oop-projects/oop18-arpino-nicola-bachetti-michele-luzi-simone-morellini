package tmw.model.item;

import tmw.model.entities.MilkEntity;

/**
 * Abstract class to implements the features and methods common to all types of
 * item.
 * <p>
 * Implementation of {@link tmw.model.item.Item}
 */
public abstract class AbstractItem implements Item {

    private final String name;
    private final String description;
    private final int points;
    private MilkEntity milk;

    /**
     * @param name        Name of the item
     * @param description Description of the item
     * @param points      Points that give the item
     */
    public AbstractItem(final String name, final String description, final int points) {
        this.name = name;
        this.description = description;
        this.points = points;
    }

    @Override
    public final String getName() {
        return this.name;
    }

    @Override
    public final String getDescription() {
        return this.description;
    }

    @Override
    public final boolean isTemporary() {
        return this instanceof TemporaryItem;
    }

    @Override
    public final int getPoints() {
        return this.points;
    }

    /**
     * Method to set the model of the character.
     * 
     * @param milk Model of the character
     */
    protected final void setMilk(final MilkEntity milk) {
        this.milk = milk;
    }

    /**
     * Method to get the model of the milk.
     * 
     * @return the model of the milk
     */
    protected final MilkEntity getMilk() {
        return milk;
    }

    @Override
    public abstract void useItem(MilkEntity milk);
}
