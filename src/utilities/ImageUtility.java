package utilities;

import java.util.Arrays;
import java.util.List;
import javafx.scene.image.Image;

/**
 * This class is used to get the {@link Image} relative to an object of the
 * game.
 *
 */

public final class ImageUtility {

    private static final String S = "texture/";
    private static final String B = "background/";

    private static final List<Image> MILK_IMAGES = Arrays.asList(new Image(S + "milk_down.png"),
            new Image(S + "milk_left.png"), new Image(S + "milk_up.png"), new Image(S + "milk_right.png"));

    private static final List<Image> ABBRACCIO_IMAGES = Arrays.asList(new Image(S + "abbraccio_down.png"),
            new Image(S + "abbraccio_left.png"), new Image(S + "abbraccio_up.png"),
            new Image(S + "abbraccio_right.png"));

    private static final List<Image> STELLA_IMAGES = Arrays.asList(new Image(S + "pandistelle_down.png"),
            new Image(S + "pandistelle_left.png"), new Image(S + "pandistelle_up.png"),
            new Image(S + "pandistelle_right.png"));

    private static final List<Image> COOKIE_IMAGES = Arrays.asList(new Image(S + "cookie_down.png"),
            new Image(S + "cookie_left.png"), new Image(S + "cookie_up.png"), new Image(S + "cookie_right.png"));

    private static final List<Image> GOCCIOLA_IMAGES = Arrays.asList(new Image(S + "gocciola_down.png"),
            new Image(S + "gocciola_left.png"), new Image(S + "gocciola_up.png"), new Image(S + "gocciola_right.png"));
    /*
     * private final static List<Image> BOSS_IMAGES = Arrays.asList( new Image(""),
     * new Image(""), new Image(""), new Image(""));
     */

    /**
     * Items textures.
     */
    private static final Image SUGAR = new Image(S + "zolletta.png");

    private static final Image SUGARCANE = new Image(S + "sugarCane.png");

    private static final Image COFFE = new Image(S + "coffe.png");

    private static final Image ENEMY_BULLET = new Image(S + "enemy_bullet.png");

    private static final Image PLAYER_BULLET = new Image(S + "player_bullet.png");

    private static final Image LACTOSE_FREE_MILK = new Image(S + "lactose_free_milk.png");

    private static final Image WHOLE_MILK = new Image(S + "whole_milk.png");

    private static final Image SKIMMED_MILK = new Image(S + "skimmed_milk.png");

    private static final Image CHOCOLATE = new Image(S + "chocolate.png");

    /**
     * Rooms background.
     */

    private static final Image ROOM = new Image(B + "simple.jpg");

    /**
     * Obstacles textures.
     */

    private static final Image OBSTACLE = new Image(S + "obstacle_wood.png");

    private static final Image DOOR_CLOSED = new Image(S + "door_closed.png");

    private static final Image DOOR_OPENED = new Image(S + "door_opened.png");

    private ImageUtility() {
    }

    /**
     * Get chocolate image.
     * 
     * @return the Image
     */
    public static Image getChocolate() {
        return CHOCOLATE;
    }

    /**
     * Get image of lactose free milk.
     * 
     * @return the Image
     */
    public static Image getLactoseFreeMilk() {
        return LACTOSE_FREE_MILK;
    }

    /**
     * Get image for whole milk.
     * 
     * @return the Image.
     */
    public static Image getWholeMilk() {
        return WHOLE_MILK;
    }

    /**
     * Get image for skimmed milk.
     * 
     * @return the Image.
     */
    public static Image getSkimmedMilk() {
        return SKIMMED_MILK;
    }

    /**
     * Get the Image of the sugar.
     * 
     * @return the Image of the sugar
     */
    public static Image getSugar() {
        return SUGAR;
    }

    /**
     * Get the Image of the sugarcane.
     * 
     * @return the Image of the sugarcane
     */
    public static Image getSugarCane() {
        return SUGARCANE;
    }

    /**
     * Get enemy bullet image.
     * 
     * @return enemy bullet image
     */
    public static Image getEnemyBullet() {
        return ENEMY_BULLET;
    }

    /**
     * Get player bullet image.
     * 
     * @return player bullet image
     */
    public static Image getPlayerBullet() {
        return PLAYER_BULLET;
    }

    /**
     * Get the image for coffee.
     * 
     * @return the coffee image
     */
    public static Image getCoffe() {
        return COFFE;
    }

    /**
     * Get the Images for the Milk.
     * 
     * @return the List of Image for the Milk
     */
    public static List<Image> getMilkImages() {
        return MILK_IMAGES;
    }

    /**
     * Get the Images for the Abbraccio.
     * 
     * @return the List of Image for the Abbraccio
     */
    public static List<Image> getAbbraccioImages() {
        return ABBRACCIO_IMAGES;
    }

    /**
     * Get the Images for the Stelle.
     * 
     * @return the List of Image for the Stelle
     */
    public static List<Image> getStelleImages() {
        return STELLA_IMAGES;
    }

    /**
     * Get the Images for the Cookie.
     * 
     * @return the List of Image for the Cookie
     */
    public static List<Image> getCookieImages() {
        return COOKIE_IMAGES;
    }

    /**
     * Get the Images for the Gocciole.
     * 
     * @return the List of Image for the Gocciole
     */
    public static List<Image> getGoccioleImages() {
        return GOCCIOLA_IMAGES;
    }

    /**
     * Get the right image of background based on which room is requested.
     * 
     * @return the image
     */

    /**
     * Get the obstacle image.
     * 
     * @return the image
     */
    public static Image getObstacle() {
        return OBSTACLE;
    }

    /**
     * Get opened door image.
     * 
     * @return the image
     */
    public static Image getDoorOpened() {
        return DOOR_OPENED;
    }

    /**
     * Get closed door image.
     * 
     * @return the image
     */
    public static Image getDoorClosed() {
        return DOOR_CLOSED;
    }

    /**
     * 
     * @param room
     * @return
     */
    public static Image getRoomBackground(final Rooms room) {

        switch (room) {
        case ROOM:
            return ROOM;
        case ROOM1:
            return ROOM;
        default:
            return ROOM;
        }
    }
//
//	/**
//	 * Get the Images for the Boss
//	 * 
//	 * @return the List of Image for the Boss
//	 */
//	public static List<Image> getBossImages() {
//		return null;//BOSS_IMAGES; 
//	}

}
