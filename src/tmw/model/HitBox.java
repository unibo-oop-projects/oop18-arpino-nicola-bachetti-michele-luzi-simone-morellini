package tmw.model;

import tmw.common.P2d;

public interface HitBox {
	
	boolean isHitting(P2d pos, double radius);

}
