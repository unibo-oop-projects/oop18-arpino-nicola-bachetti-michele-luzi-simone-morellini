package utilities;

import java.util.Arrays;
import java.util.List;
import javafx.scene.image.Image;

/**
 * This class is used to get the {@link List} of {@link Image} relative to an entity
 * 
 * @author Michele Bachetti
 *
 */

public class ImageUtility {
	
	private final static List<Image> MILK_IMAGES = Arrays.asList(
			new Image(""),
			new Image(""),
			new Image(""),
			new Image(""));
	
	private final static List<Image> ABBRACCIO_IMAGES = Arrays.asList(
			new Image(""),
			new Image(""),
			new Image(""),
			new Image(""));
	
	private final static List<Image> STELLE_IMAGES = Arrays.asList(
			new Image(""),
			new Image(""),
			new Image(""),
			new Image(""));
	
	private final static List<Image> COOKIE_IMAGES = Arrays.asList(
			new Image(""),
			new Image(""),
			new Image(""),
			new Image(""));
	
	private final static List<Image> GOCCIOLE_IMAGES = Arrays.asList(
			new Image(""),
			new Image(""),
			new Image(""),
			new Image(""));
	
	private final static List<Image> BOSS_IMAGES = Arrays.asList(
			new Image(""),
			new Image(""),
			new Image(""),
			new Image(""));
	
	private ImageUtility() {}
	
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
		return STELLE_IMAGES;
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
		return GOCCIOLE_IMAGES;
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
