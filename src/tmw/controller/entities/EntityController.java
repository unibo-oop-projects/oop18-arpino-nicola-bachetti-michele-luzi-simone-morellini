package tmw.controller.entities;

import tmw.model.GameEntity;

public interface EntityController {
	
	void update();
	
	void draw();
	
	GameEntity getEntity();
	
	void delete();

}
