package tmw.model;

import tmw.common.*;

public class CircleHitBox implements HitBox {
	
	private P2d center;
	private double radius;
	
	public CircleHitBox(P2d center, double radius) {
		// TODO Auto-generated constructor stub
		this.center = center;
		this.radius = radius;
	}

	public double getRadius() {
		return radius;
	}

	@Override
	public boolean isHitting(P2d pos, double radius) {
		return false;
		// TODO Auto-generated method stub
		//return new V2d(pos,center).module() <= radius+this.radius;
	}

}
