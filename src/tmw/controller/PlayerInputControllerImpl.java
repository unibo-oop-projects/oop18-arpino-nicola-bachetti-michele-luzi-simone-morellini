package tmw.controller;


import java.util.List;

import javafx.geometry.Point2D;
import tmw.common.CharacterStates;
import tmw.common.P2d;
import tmw.common.V2d;
import tmw.controller.world.WorldController;
import tmw.model.entities.MilkEntity;
import tmw.view.level.AbstractLevelView;

public class PlayerInputControllerImpl implements PlayerInputController{
	
	private final AbstractLevelView LevelView;
	private long lastUpdate = 0;
	private final WorldController worldController;
	private final MilkEntity milk;
	private P2d newPosition;
	private final List<CharacterStates> commandList;
	
	public PlayerInputControllerImpl(AbstractLevelView view, WorldController world, MilkEntity milk) {
		this.LevelView = view;
		this.worldController = world;
		this.milk = milk;
		this.commandList = LevelView.getCommandList();
	}

	private P2d getNewPosition(V2d vel) {
		this.milk.setVel(vel);
		final long time = System.currentTimeMillis();
		final long timeFromLastUpdate = time- this.lastUpdate;
		this.lastUpdate = time;
		double positionX = this.milk.getCurrentPos().getX() + (this.milk.getCurrentVel().getX() * timeFromLastUpdate);
		double positionY = this.milk.getCurrentPos().getY() + (this.milk.getCurrentVel().getY() * timeFromLastUpdate);
		if(positionX < 0) {
			positionX = 0;
		}else if (positionX > worldController.getGameWorld().getWorldArea().getWidth() - (milk.getBoundary().getWidth() / 2)) {
			positionX = worldController.getGameWorld().getWorldArea().getWidth() - (milk.getBoundary().getWidth() / 2);
		}
		if(positionY < 0) {
			positionY = 0;
		}else if (positionY > worldController.getGameWorld().getWorldArea().getHeight() - (milk.getBoundary().getHeight() / 2)) {
			positionY = worldController.getGameWorld().getWorldArea().getHeight() - (milk.getBoundary().getHeight() / 2);
		}
		return new P2d(positionX, positionY);
		
	}
	
	
	

	private void update(final V2d vel) {
		newPosition = getNewPosition(vel);
		this.milk.update(newPosition);
	}


	private void shoot() {
		// TODO Auto-generated method stub
		
	}

	//nota bene: da aggiungere i casi di shhot
	@Override
	public void update() {
		commandList.forEach(e-> {
			switch (e) {
			case MOVE_UP:
				update(new V2d(0 , 1));
				break;
			case MOVE_DOWN:
				update(new V2d(0 , -1));
				break;
			case MOVE_LEFT:
				update(new V2d(-1 , 0));
				break;
			case MOVE_RIGHT:
				update(new V2d(1 , 0));
				break;
			case ITEM1:
//				chiamo il playerController ed elimino un item
//				uguale per tutte le altre cifre
			default:
				break;
			}
		
		});
	}

}
