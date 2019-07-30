package tmw.model.entities;

import tmw.model.GameEntity;

public interface MilkEntity extends GameEntity, ShooterEntity{

	boolean thisIsTheEnd();
	
	void heal(int amount);
	
	int getTimeForReload();
	
	void setTimeForReload(int timeForReload);
	
	void setDefaultTimeForReload();
	
	
}
