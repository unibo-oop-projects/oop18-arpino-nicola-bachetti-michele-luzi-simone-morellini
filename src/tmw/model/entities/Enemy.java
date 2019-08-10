package tmw.model.entities;

import tmw.model.GameEntity;

public interface Enemy extends GameEntity {

    int getScore();
    
    int getContatcDamage();
}
