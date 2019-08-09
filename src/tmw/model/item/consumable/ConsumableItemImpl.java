package tmw.model.item.consumable;

import javafx.geometry.Dimension2D;
import tmw.common.P2d;
import tmw.model.entities.MilkEntity;
import tmw.model.item.AbstractItem;

/**
 * A type of item that, when used, restore a percentage of the character's life.
 * <p>
 * Extension of {@link tmw.model.item.AbstractItem}
 */
public class ConsumableItemImpl extends AbstractItem {

    private final ConsumableItemType type;

    /**
     * @param type      The type of the consumable where all his information is
     *                  contained
     * @param pos       A {@link P2d} which represents the position of the item in
     *                  the map
     * @param fieldSize A {@link Dimension2D} which represents the resolution of the
     *                  game
     */
    public ConsumableItemImpl(final ConsumableItemType type, final P2d pos, final Dimension2D fieldSize) {
        super(type.getName(), type.getDescription(), type.getPoints(), pos, new Dimension2D(
                fieldSize.getWidth() * type.getProportion(), fieldSize.getHeight() * type.getProportion()));
        this.type = type;
    }

    /**
     * Method to increase character's life when he uses a consumable.
     * 
     * @param milk The model of the milk character
     */
    @Override
    public void useItem(final MilkEntity milk) {
        this.setMilk(milk);
        this.getMilk().heal((int) Math.round(this.getMilk().getMaxHp() * type.getMultiplier()));
    }

    @Override
    public void setDimension(final Dimension2D dimension) {
        this.dimension = new Dimension2D(type.getProportion() * dimension.getWidth(), type.getProportion()* dimension.getWidth());
    }
}
