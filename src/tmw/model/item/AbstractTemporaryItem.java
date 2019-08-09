package tmw.model.item;

import tmw.model.entities.MilkEntity;

/**
 * Abstract class to implements the use of the temporary item using a thread to
 * cancel the effects once the duration is over.
 * <p>
 * Implementation of {@link tmw.model.item.TemporaryItem} <br>
 * Extension of {@link tmw.model.item.AbstractItem}
 */
public abstract class AbstractTemporaryItem extends AbstractItem implements TemporaryItem {

    private static final int SECOND_IN_MILLIS = 1000;

    /**
     * @param name        Name of the item
     * @param description Description of the item
     * @param points      Points that give the item
     */
    public AbstractTemporaryItem(final String name, final String description, final int points) {
        super(name, description, points);
    }

    /**
     * the use of a {@link TemporaryItem} consists in the activation of its effect
     * and, once its duration is over, cancel that effect.
     * 
     * @param milk Model of the character
     */
    @Override
    public final void useItem(final MilkEntity milk) {
        this.setMilk(milk);
        activeEffect();
        new Thread() {
            @Override
            public void run() {
                try {
                    sleep(getDuration() * SECOND_IN_MILLIS);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                cancelEffect();
            }
        }.start();
    }

    @Override
    public abstract void activeEffect();

    @Override
    public abstract void cancelEffect();
}
