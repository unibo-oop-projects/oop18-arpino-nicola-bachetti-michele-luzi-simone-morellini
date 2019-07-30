package utilities;

import java.util.Arrays;
import java.util.List;
import javafx.scene.image.Image;

/**
 * This class is used to get the {@link Image} relative to an object of the game
 * 
 * @author Michele Bachetti
 *
 */

public class ImageUtility {
	
	private final static String s;
	
	private final static List<Image> MILK_IMAGES = Arrays.asList(
			new Image("milk_down.png"),
			new Image("milk_left.png"),
			new Image("milk_up.png"),
			new Image("milk_right.png"));
	
	private final static List<Image> ABBRACCIO_IMAGES = Arrays.asList(
			new Image("abbraccio_down.png"),
			new Image("abbraccio_left.png"),
			new Image("abbraccio_up.png"),
			new Image("abbraccio_right.png"));
	
	private final static List<Image> STELLA_IMAGES = Arrays.asList(
			new Image("pandistelle_down.png"),
			new Image("pandistelle_left.png"),
			new Image("pandistelle_up.png"),
			new Image("pandistelle_right.png"));
	
	private final static List<Image> COOKIE_IMAGES = Arrays.asList(
			new Image("cookie_down.png"),
			new Image("cookie_left.png"),
			new Image("cookie_up.png"),
			new Image("cookie_right.png"));
	
	private final static List<Image> GOCCIOLA_IMAGES = Arrays.asList(
			new Image("gocciola_down.png"),
			new Image("gocciola_left.png"),
			new Image("gocciola_up.png"),
			new Image("gocciola_right.png"));
	
	private final static List<Image> BOSS_IMAGES = Arrays.asList(
			new Image(""),
			new Image(""),
			new Image(""),
			new Image(""));
	
	private final static Image ZUCCHERO = new Image("zucchero.png");
	
	private final static Image ZOLLETTA = new Image("zolletta.png");
	
	
	private ImageUtility() {}
	
	/**
	 * Get the Image of the sugar bag
	 * 	
	 * @return the Image of the sugar bag
	 */
	public static Image getZucchero() {
		return ZUCCHERO;
	}
	
	/**
	 * Get the Image of the sugar cube
	 * 	
	 * @return the Image of the sugar cube
	 */
	public static Image getZolletta() {
		return ZOLLETTA;
	}
	
	/**
	 * Get the Images for the Milk
	 * 
	 * @return the List of Image for the Milk
	 */
	public static List<Image> getMilkImages() {
		return MILK_IMAGES; 
	}
	
	/**
	 * Get the Images for the Abbraccio
	 * 
	 * @return the List of Image for the Abbraccio
	 */
	public static List<Image> getAbbraccioImages() {
		return ABBRACCIO_IMAGES;
	}
	
	/**
	 * Get the Images for the Stelle
	 * 
	 * @return the List of Image for the Stelle
	 */
	public static List<Image> getStelleImages() {
		return STELLA_IMAGES;
	}
	
	/**
	 * Get the Images for the Cookie
	 * 
	 * @return the List of Image for the Cookie
	 */
	public static List<Image> getCookieImages() {
		return COOKIE_IMAGES;
	}
	
	/**
	 * Get the Images for the Gocciole
	 * 
	 * @return the List of Image for the Gocciole
	 */
	public static List<Image> getGoccioleImages() {
		return GOCCIOLA_IMAGES;
	}

	/**
	 * Get the Images for the Boss
	 * 
	 * @return the List of Image for the Boss
	 */
	public static List<Image> getBossImages() {
		return BOSS_IMAGES; 
	}
	
}
