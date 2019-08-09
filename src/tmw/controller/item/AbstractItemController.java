package tmw.controller.item;

import com.sun.javafx.binding.SelectBinding.AsBoolean;

import tmw.view.MainView;

/**
 * Abstract controller for powerUp
 *
 */
public abstract class AbstractItemController {

	private final MainView mainView;
	
	/**
	 * Public constructor.
	 * @param mainView main view
	 */
	public AbstractItemController(final MainView mainView) {
		this.mainView = mainView;
	}
	
	/**
	 * draw the item
	 */
	public void draw() {
		this.mainView.render(this);
	}
}
