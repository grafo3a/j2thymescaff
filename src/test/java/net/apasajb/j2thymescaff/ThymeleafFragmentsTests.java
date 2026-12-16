package net.apasajb.j2thymescaff;

import static org.junit.jupiter.api.Assertions.assertTrue;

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
		
		String regexJava = "(.*)" + valeurFor + "(.*)" + texteLabel + "(.*)";
		assertTrue(newBaliseLabel.matches(regexJava));
	}
	
	@Test
	@DisplayName("If a new input is not valid, throws an exception")
	void isInputGeneratorValid_InputGeneratorNotValid_throwsException() {
		
		String idInput = "bonId";
		String nameInput = "bonNom";
		ThymeleafFragments thymeleafFragments = new ThymeleafFragments();
		String newBaliseInput = thymeleafFragments.getBaliseTextInputForm(idInput, nameInput);
		
		System.out.println("\n====> " + newBaliseInput);
		
		String regexJava = "(.*)" + idInput + "(.*)" + nameInput + "(.*)";
		assertTrue(newBaliseInput.matches(regexJava));
	}
}
