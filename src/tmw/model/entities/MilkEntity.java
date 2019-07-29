package tmw.model.entities;

public interface MilkEntity extends MovingEntity, ShooterEntity{

	boolean thisIsTheEnd();
	
	void heal(int amount);
	
	void setTimeForReload(int timeForReload);
	
	void setDefaultTimeForReload();
}
