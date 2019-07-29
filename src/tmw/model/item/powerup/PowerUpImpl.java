package tmw.model.item.powerup;

import tmw.model.item.AbstractItem;
import tmw.model.item.TemporaryItem;

/**
 * Implementation of {@link tmw.model.item.powerup.PowerUp}
 * 
 * @author luzzo
 */
public class PowerUpImpl extends AbstractItem implements TemporaryItem{

	//private final ModelCharacter character;
	private final PowerUpType type;
	
	//TODO param
	public PowerUpImpl(PowerUpType type /*,ModelCharacter character*/) {
		super(type.getName(), type.getDescription(), type.getPoints());
		this.type=type;
		
		
		// TODO Auto-generated constructor stub
	}

	@Override
	public void run() {
		
		switch (type) {
		case WHITE_SUGAR:
			//character.setFrequencyBullet(character.getFrequencyBullet+character.getFrequencyBullet*type.getMultiplier);
			break;
		case SUGAR_CANE:
			//character.setSpeed(character.getSpeed+character.getSpeed*type.getMultiplier);
			break;
		}
		
		// TODO Auto-generated method stub
		
	}

	@Override
	public void stop() {
		
		switch (type) {
		case WHITE_SUGAR:
			//character.setFrequencyBullet(character.DEFAULT_FREQUENCY_BULLET);
			break;
		case SUGAR_CANE:
			//character.setSpeed(character.DEFAULT_SPEED);
			break;
		}
		
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getDuration() {
		return type.getDuration();
	}

}
