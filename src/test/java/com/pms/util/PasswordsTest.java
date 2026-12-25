package com.pms.util;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class PasswordsTest {

	@Test
	public void acceptsOnlyTheOriginalPassword() {
		String stored = Passwords.hash("example-pass");
		assertTrue(Passwords.matches("example-pass", stored));
		assertFalse(Passwords.matches("Example-pass", stored));
		assertFalse(stored.contains("example-pass"));
	}

	@Test
	public void saltsEveryHash() {
		assertNotEquals(Passwords.hash("example-pass"), Passwords.hash("example-pass"));
	}

	@Test
	public void rejectsMalformedStoredValues() {
		assertFalse(Passwords.matches("x", "plaintext"));
		assertFalse(Passwords.matches("x", "a:b:c"));
	}
}
