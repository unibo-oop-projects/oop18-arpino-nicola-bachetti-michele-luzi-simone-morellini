package tmw.controller.hud;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import tmw.controller.world.WorldController;
import tmw.model.item.Item;
import tmw.model.item.consumable.HealingItemType;
import tmw.model.item.equipment.EquipmentType;
import tmw.model.item.powerup.PowerUpType;
import tmw.view.hud.HudView;
import utilities.ImageUtility;

/**
 * Class that handle hud.
 *
 */
public class HudControllerImpl implements HudController {

    private static final int MIN_SCORE = 0;

    private final HudView hudView;
    private final WorldController worldController;
    private List<Optional<Item>> inventoryList = new ArrayList<>();
    private double lifeValue;
    private int score = MIN_SCORE;
    private final List<ImageView> imagelist = new ArrayList<ImageView>();
    @FXML
    private ProgressBar life;
    @FXML
    private ImageView item1 = new ImageView();
    @FXML
    private ImageView item2 = new ImageView();
    @FXML
    private ImageView item3 = new ImageView();
    @FXML
    private ImageView item4 = new ImageView();
    @FXML
    private ImageView item5 = new ImageView();
    @FXML
    private javafx.scene.control.Label pointsLabel;
    @FXML
    private javafx.scene.control.Label dialogLabel;

    /**
     * Public constructor.
     * 
     * @param worldController world controller
     */
    public HudControllerImpl(final WorldController worldController) {
        this.hudView = new HudView();
        this.hudView.getLoader().setController(this);
        this.worldController = worldController;

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void draw() {
        this.updateHudValue();
        this.fillImageList();
        this.clearImage();
        this.life.setProgress(lifeValue >= 0 ? lifeValue / this.worldController.getPlayer().getMaxHp() : 0);
        this.pointsLabel.setText(Integer.toString(score));
        this.inventoryList.forEach(e -> {
            if (e.isPresent()) {
                if (e.get().getName().equals(HealingItemType.LACTOSE_FREE_MILK.getName())) {
                    this.setImage(this.inventoryList.indexOf(e), ImageUtility.getLactoseFreeMilk());
                }
                if (e.get().getName().equals(HealingItemType.SKIMMED_MILK.getName())) {
                    this.setImage(this.inventoryList.indexOf(e), ImageUtility.getSkimmedMilk());
                }
                if (e.get().getName().equals(HealingItemType.WHOLE_MILK.getName())) {
                    this.setImage(this.inventoryList.indexOf(e), ImageUtility.getWholeMilk());
                }
                if (e.get().getName().equals(EquipmentType.CHOCOLATE.getName())) {
                    this.setImage(this.inventoryList.indexOf(e), ImageUtility.getChocolate());
                }
                if (e.get().getName().equals(EquipmentType.COFFEE.getName())) {
                    this.setImage(this.inventoryList.indexOf(e), ImageUtility.getCoffe());
                }
                if (e.get().getName().equals(PowerUpType.SUGAR_CANE.getName())) {
                    this.setImage(this.inventoryList.indexOf(e), ImageUtility.getSugarCane());
                }
                if (e.get().getName().equals(PowerUpType.WHITE_SUGAR.getName())) {
                    this.setImage(this.inventoryList.indexOf(e), ImageUtility.getSugar());
                }
            }
        });
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Parent getHud() {
        return this.hudView.getHud();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void updateHudValue() {
        this.score = this.worldController.getActualScore();
        this.lifeValue = this.worldController.getPlayer().getHp();
        this.inventoryList = this.worldController.getPlayer().getInventory().getAll();

    }

    /**
     * Fill the list with the imageView.
     */
    private void fillImageList() {
        this.imagelist.clear();
        this.imagelist.add(this.item1);
        this.imagelist.add(this.item2);
        this.imagelist.add(this.item3);
        this.imagelist.add(this.item4);
        this.imagelist.add(this.item5);
    }

    /**
     * Clear all the imageView.
     */
    private void clearImage() {
        this.imagelist.forEach(e -> {
            e.setImage(null);
        });
    }

    /**
     * Set the image in the imageList.
     * 
     * @param index list index
     * @param image item image
     */
    private void setImage(final int index, final Image image) {
        this.imagelist.get(index).setImage(image);

    }
}
