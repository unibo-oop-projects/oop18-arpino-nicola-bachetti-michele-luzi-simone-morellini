package tmw.controller.entities;

import tmw.model.GameEntity;

public interface EntityController {
	
	void update(double dt);
	
	void draw();
	
	GameEntity getEntity();
	
	void delete();

}
