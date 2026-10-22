package net.apasajb.j2thymescaff;


/**
 * Contains methods that return Thymeleaf fragments.
 */
public class ThymeleafFragments {
	
	public String ecrireLabel(String elementFor, String texteLabel) {
		return "<label for='" + elementFor + "'><i>" + texteLabel + "</i></label>";
	}
}
