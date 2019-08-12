package tmw.controller.hud;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import tmw.controller.world.WorldController;
import tmw.model.item.Item;
import tmw.model.item.consumable.ConsumableItemType;
import tmw.model.item.equipment.EquipmentType;
import tmw.model.item.powerup.PowerUpType;
import tmw.view.hud.HudView;
import utilities.ImageUtility;

/**
 * Class that handle hud.
 *
 */
public class HudControllerImpl implements HudController {

    private static final int DEFAULT_LIFE = 100;

    private final HudView hudView;
    private final WorldController worldController;
    private List<Optional<Item>> inventoryList = new ArrayList<>();
    private int lifeValue = DEFAULT_LIFE;
    private int score = 0;
    @FXML
    private ProgressBar life;
    @FXML
    private Pane pane1;
    @FXML
    private Pane pane2;
    @FXML
    private Pane pane3;
    @FXML
    private Pane pane4;
    @FXML
    private Pane pane5;
    @FXML
    private ImageView item1;
    @FXML
    private ImageView item2;
    @FXML
    private ImageView item3;
    @FXML
    private ImageView item4;
    @FXML
    private ImageView item5;
    @FXML
    private javafx.scene.control.Label pointsLabel;
    @FXML
    private javafx.scene.control.Label dialogLabel;
    private final List<ImageView> imagelist = new ArrayList<>();

    /**
     * Public constructor.
     * 
     * @param worldController world controller
     */
    public HudControllerImpl(final WorldController worldController) {
        hudView = new HudView();
        hudView.getLoader().setController(this);
        this.worldController = worldController;
        fullImageList();

    }

    @Override
    public void draw() {
        this.updateHudValue();
        life.setProgress(lifeValue);
        pointsLabel.setText(Integer.toString(score));
        //        inventoryList.forEach(e -> {
        //            if (e.isPresent()) {
        //                System.out.println(e.get().getName());
        //            }
        //        });
        if (inventoryList.get(0).isPresent()) {
            System.out.println(inventoryList.get(0).get().getName());
        }else {
            System.out.println("vuoto");
        }
        inventoryList.forEach(e -> {
            if (e.isPresent()) {
                if (e.get().getName().equals(ConsumableItemType.LACTOSE_FREE_MILK.getName())) {
                    imagelist.get(inventoryList.indexOf(e)).setImage(ImageUtility.getLactoseFreeMilk());
                }
                if (e.get().getName().equals(ConsumableItemType.SKIMMED_MILK.getName())) {
                    imagelist.get(inventoryList.indexOf(e)).setImage(ImageUtility.getSkimmedMilk());
                }
                if (e.get().getName().equals(ConsumableItemType.WHOLE_MILK.getName())) {
                    imagelist.get(inventoryList.indexOf(e)).setImage(ImageUtility.getWholeMilk());
                }
                if (e.get().getName().equals(EquipmentType.CHOCOLATE.getName())) {
                    imagelist.get(inventoryList.indexOf(e)).setImage(ImageUtility.getChocolate());
                }
                if (e.get().getName().equals(EquipmentType.COFFEE.getName())) {
                    imagelist.get(inventoryList.indexOf(e)).setImage(ImageUtility.getCoffe());
                }
                if (e.get().getName().equals(PowerUpType.SUGAR_CANE.getName())) {
                    imagelist.get(inventoryList.indexOf(e)).setImage(ImageUtility.getSugarCane());
                }
                if (e.get().getName().equals(PowerUpType.WHITE_SUGAR.getName())) {
                    imagelist.get(inventoryList.indexOf(e)).setImage(ImageUtility.getSugar());
                }
            }
        });
    }

    @Override
    public Parent getHud() {
        return this.hudView.getHud();
    }

    @Override
    public void updateHudValue() {
        this.score = this.worldController.getActualScore();
        this.lifeValue = this.worldController.getPlayer().getHp();
        this.inventoryList = this.worldController.getPlayer().getInventory().getAll();

    }

    private void fullImageList() {
        this.imagelist.add(item1);
        this.imagelist.add(item2);
        this.imagelist.add(item3);
        this.imagelist.add(item4);
        this.imagelist.add(item5);
    }

}
