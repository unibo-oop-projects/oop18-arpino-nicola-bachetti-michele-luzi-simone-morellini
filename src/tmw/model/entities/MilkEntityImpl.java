package tmw.model.entities;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import tmw.common.V2d;
import tmw.model.AbstractGameEntity;

public class MilkEntityImpl extends AbstractGameEntity implements MilkEntity{
	
	private final static int DEFAULT_HP_MILK = 100;
	private final static int TIME_TO_SHOOT = 60;
	private final static double DIMENSION_PROPORTION_MILK = 0.04;
	private final static int DEFAULT_RELOAD_TIME = 2;
	private final static int DEFAULT_DAMAGE = 20;
	
	private int timeToShoot;
	private int reloadTime;
	private int damage;

	public MilkEntityImpl(final Point2D pos, final V2d vel, final Dimension2D fieldSize) {
		super(Type.MILK, pos, vel, DEFAULT_HP_MILK, 
				new Dimension2D(fieldSize.getWidth() * DIMENSION_PROPORTION_MILK, 
								fieldSize.getHeight() * DIMENSION_PROPORTION_MILK));
		
		this.timeToShoot = TIME_TO_SHOOT;
		this.reloadTime = DEFAULT_RELOAD_TIME;
		this.damage = DEFAULT_DAMAGE;
	}
	
	public synchronized Point2D getCentralPoint() {
		final Point2D upperLeftCorner = new Point2D(this.getBoundary().getMinX(), this.getBoundary().getMinY());
		final Point2D lowerLeftCorner = new Point2D(this.getBoundary().getMaxX(), this.getBoundary().getMaxY());
		return upperLeftCorner.midpoint(lowerLeftCorner);
	}
	
	@Override
	public void shoot() {
		// TODO Auto-generated method stub
		if(this.readyToShoot()) {
			this.timeToShoot = TIME_TO_SHOOT;
		}
	}
	
	@Override
	public boolean thisIsTheEnd() {
		// TODO Auto-generated method stub
		return this.isAlive();
	}

	@Override
	public void update(final Point2D newPosition) {
		// TODO Auto-generated method stub
		this.setPos(newPosition);
		this.timeToShoot -= this.reloadTime;
	}

	@Override
	public void heal(int amount) {
		// TODO Auto-generated method stub
		this.hp+=amount;
		if(this.hp > DEFAULT_HP_MILK) 
			this.hp = DEFAULT_HP_MILK;
	}

	@Override
	public boolean readyToShoot() {
		// TODO Auto-generated method stub
		return this.timeToShoot < 0;
	}

	@Override
	public void setTimeForReload(int timeForReload) {
		// TODO Auto-generated method stub
		this.reloadTime = timeForReload;
	}

	@Override
	public void setDefaultTimeForReload() {
		// TODO Auto-generated method stub
		this.reloadTime = DEFAULT_RELOAD_TIME;
	}

	@Override
    public int getTimeForReload() {
        return this.reloadTime;
    }
	
	@Override
    public void setDefaultDamage() {
        this.damage = DEFAULT_DAMAGE;
    }
	
	@Override
    public void setDamage(int newDamage) {
        this.damage = newDamage;
    }
	
	@Override
    public int getDefaultDamage() {
        return DEFAULT_DAMAGE;
    }
	
	@Override
    public int getMaxHp() {
        return DEFAULT_HP_MILK;
    }
	
	@Override
    public int getDamage() {
        // TODO Auto-generated method stub
        return this.damage;
    }
	
	@Override
    public int getDefaultTimeForReload() {
        return DEFAULT_RELOAD_TIME;
    }
}
