package com.pms.util;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** Salted PBKDF2 password hashing, stored as iterations:salt:hash. */
public final class Passwords {

	private static final int ITERATIONS = 210_000;
	private static final int SALT_BYTES = 16;
	private static final int HASH_BITS = 256;

	private Passwords() {
	}

	public static String hash(String password) {
		byte[] salt = new byte[SALT_BYTES];
		new SecureRandom().nextBytes(salt);
		Base64.Encoder encoder = Base64.getEncoder();
		return ITERATIONS + ":" + encoder.encodeToString(salt) + ":"
				+ encoder.encodeToString(derive(password, salt, ITERATIONS));
	}

	public static boolean matches(String password, String stored) {
		String[] parts = stored.split(":");
		if (parts.length != 3) {
			return false;
		}
		try {
			byte[] salt = Base64.getDecoder().decode(parts[1]);
			byte[] expected = Base64.getDecoder().decode(parts[2]);
			return MessageDigest.isEqual(expected,
					derive(password, salt, Integer.parseInt(parts[0])));
		} catch (IllegalArgumentException e) {
			return false;
		}
	}

	private static byte[] derive(String password, byte[] salt, int iterations) {
		try {
			PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, iterations, HASH_BITS);
			return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA512")
					.generateSecret(spec).getEncoded();
		} catch (GeneralSecurityException e) {
			throw new IllegalStateException("Password hashing unavailable", e);
		}
	}
}
