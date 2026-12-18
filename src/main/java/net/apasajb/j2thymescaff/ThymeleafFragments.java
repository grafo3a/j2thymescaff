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
	public String getBaliseLabel(String elementFor, String texteLabel) {
		
		String newBalise = """
				<label for='%s'><i>%s</i></label>
				""".formatted(elementFor, texteLabel);
		
		return newBalise;
	}
	
	/**
	 * Returns an html input tag as a string.
	 * @param idInput
	 * @param nameInput
	 * @return
	 */
	public String getBaliseTextInputForm(String idInput, String nameInput) {
		return "<input type=\"text\" id=\"" + idInput + "\" name=\"" + nameInput + "\" class=\"\" required />";
	}
}
