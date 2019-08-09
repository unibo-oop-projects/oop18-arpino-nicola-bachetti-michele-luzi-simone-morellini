package tmw.model.entities;

import tmw.model.GameEntity;

public interface MilkEntity extends GameEntity {

	boolean thisIsTheEnd();
	
	void heal(int amount);
	
	int getDefaultTimeForReload();

	int getTimeForReload();
	
	int getMaxHp();
	
	int getDefaultDamage();
	
	double getDefaultSpeed();
	
	int getDamage();
	
	void setDamage(int newDamage);
	
	void setTimeForReload(int timeForReload);
	
	void setDefaultTimeForReload();
	
	void setDefaultDamage();
	
	void setDefaultSpeed();

}
