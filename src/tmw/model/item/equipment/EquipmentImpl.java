package tmw.model.item.equipment;

import tmw.model.entities.MilkEntity;
import tmw.model.item.AbstractTemporaryItem;

/**
 * A type of item that, when used, increases the damage inflicted by the
 * character of a percentage for a specific period of time.
 * <p>
 * Extension of {@link tmw.model.item.AbstractTemporaryItem}
 */
public class EquipmentImpl extends AbstractTemporaryItem {

    private final EquipmentType type;

    /**
     * @param type The type of the equipment where all his information is contained
     * @param milk The model of the milk character
     */
    public EquipmentImpl(final EquipmentType type, final MilkEntity milk) {
        super(type.getName(), type.getDescription(), type.getPoints(), milk);
        this.type = type;
    }

    @Override
    public final void activeEffect() {
        this.getMilk().setDamage((int) Math.round(this.getMilk().getDefaultDamage() * type.getMultiplier()));
    }

    @Override
    public final void cancelEffect() {
        this.getMilk().setDefaultDamage();
    }

    @Override
    public final int getDuration() {
        return type.getDuration();
    }
}
