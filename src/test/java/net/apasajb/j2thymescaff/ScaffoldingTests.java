package net.apasajb.j2thymescaff;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Contains test methods for Scaffolding.java.
 */
public class ScaffoldingTests {
	
	@Test
	@DisplayName("If a class is not a valid JPA Entity, throws an exception")
	void isValidJpaEntity_notValidJpaEntity_throwsException() {
		
		Scaffolding scaffolding = new Scaffolding();
		Compte compte = new Compte();
		
		assertTrue(scaffolding.isValidJpaEntity(compte));
	}
}
