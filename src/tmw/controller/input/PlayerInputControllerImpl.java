package tmw.controller.input;


import java.util.List;

import tmw.common.CharacterStates;
import tmw.common.V2d;
import tmw.view.level.AbstractLevelView;

public class PlayerInputControllerImpl implements PlayerInputController{
	
	private final AbstractLevelView LevelView;
	private CharacterStates item;
	private V2d vel;
	private final List<CharacterStates> commandList;
	
	/**
	 * Public constructor
	 * @param view Level view
	 */
	public PlayerInputControllerImpl(AbstractLevelView view) {
		this.LevelView = view;
		this.commandList = LevelView.getCommandList();
	}

	
	@Override
	public CharacterStates update() {
		final CharacterStates state = commandList.isEmpty() ? CharacterStates.EMPTY_COMMAND : commandList.get(0);
		if(state!= CharacterStates.EMPTY_COMMAND) {
			this.commandList.remove(0);
		}
			switch (state) {
			case MOVE_UP:
				this.vel = new V2d(0 , -1);
				return CharacterStates.MOVE;
			case MOVE_DOWN:
				this.vel = new V2d(0 , 1);
				return CharacterStates.MOVE;
			case MOVE_LEFT:
				this.vel = new V2d(-1 , 0);
				return CharacterStates.MOVE;
			case MOVE_RIGHT:
				this.vel = new V2d(1 , 0);
				return CharacterStates.MOVE;
			case SHOOT_UP:
				this.vel = new V2d(0 , -1);
				return CharacterStates.SHOOT;
			case SHOOT_DOWN:
				this.vel = new V2d(0 , 1);
				return CharacterStates.SHOOT;
			case SHOOT_LEFT:
				this.vel = new V2d(-1 , 0);
				return CharacterStates.SHOOT;
			case SHOOT_RIGHT:
				this.vel = new V2d(1 , 0);
				return CharacterStates.SHOOT;
			case ITEM1:
				this.item = CharacterStates.ITEM1;
				return CharacterStates.INVENTORY;
			case ITEM2:
				this.item = CharacterStates.ITEM2;
				return CharacterStates.INVENTORY;
			case ITEM3:
				this.item = CharacterStates.ITEM3;
				return CharacterStates.INVENTORY;
			case ITEM4:
				this.item = CharacterStates.ITEM4;
				return CharacterStates.INVENTORY;
			case ITEM5:
				this.item = CharacterStates.ITEM5;
				return CharacterStates.INVENTORY;
			default:
				return CharacterStates.EMPTY_COMMAND;
			}
	}

	@Override
	public V2d getVel() {
		return this.vel;
	}


	@Override
	public CharacterStates getItem() {
		return this.item;
	}


	@Override
	public void cleanCommand() {
		if(!this.commandList.isEmpty()) {
			this.commandList.remove(0);
		}
	}

}
