package tmw.controller;



public class HudControllerImpl implements HudController{
	
	private final StageController stageController;
	private final MainController controller;

	public HudControllerImpl(StageController stageController , MainController controller) {
		this.stageController = stageController;
		this.controller = controller;
	}
	
	@Override
	public void start() {
	}

}
