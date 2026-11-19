package net.apasajb.j2thymescaff;


/**
 * Contains methods that return Thymeleaf fragments.
 */
public class ThymeleafFragments {
	
	/**
	 * Returns an html label as a string.
	 * @param elementFor
	 * @param texteLabel
	 * @return
	 */
<<<<<<< HEAD
	public String getLabel(String elementFor, String texteLabel) {
=======
	public String ecrireLabel(String elementFor, String texteLabel) {
>>>>>>> 21c08b86d14f49bd99620cf68976849469bbe8ad
		return "<label for='" + elementFor + "'><i>" + texteLabel + "</i></label>";
	}
}
