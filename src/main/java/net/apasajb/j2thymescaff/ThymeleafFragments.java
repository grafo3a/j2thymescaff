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
	public String ecrireLabel(String elementFor, String texteLabel) {
		return "<label for='" + elementFor + "'><i>" + texteLabel + "</i></label>";
	}
}
