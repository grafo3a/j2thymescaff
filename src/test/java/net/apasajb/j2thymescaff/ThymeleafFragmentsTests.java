package net.apasajb.j2thymescaff;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ThymeleafFragmentsTests {
	
	@Test
	@DisplayName("If a new label is not valid, throws an exception")
	void isLabelGeneratorValid_LabelGeneratorNotValid_throwsException() {
		
		String valeurFor = "bonneBalise";
		String texteLabel = "texteLabel";
		ThymeleafFragments thymeleafFragments = new ThymeleafFragments();
		String newBaliseLabel = thymeleafFragments.getBaliseLabel(valeurFor, texteLabel);
		
		String regexJava = "^(.*)" + valeurFor + "(.*)" + texteLabel + "(.*)$";
		Pattern pattern = Pattern.compile(regexJava, Pattern.CASE_INSENSITIVE);
		Matcher matcher = pattern.matcher(newBaliseLabel);
		boolean isPatternPresent = false;
		isPatternPresent = matcher.find();
		
		assertTrue(isPatternPresent);
	}
	
	
	
	@Test
	@DisplayName("If a new input is not valid, throws an exception")
	void isInputGeneratorValid_InputGeneratorNotValid_throwsException() {
		
		String idInput = "bonId";
		String nameInput = "bonNom";
		ThymeleafFragments thymeleafFragments = new ThymeleafFragments();
		String newBaliseInput = thymeleafFragments.getBaliseTextInputForm(idInput, nameInput);
		String regexJava = "(.*)" + idInput + "(.*)" + nameInput + "(.*)";
		
		assertTrue(newBaliseInput.matches(regexJava));
	}
}
