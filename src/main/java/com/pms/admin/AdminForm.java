package com.pms.admin;

import javax.servlet.http.HttpServletRequest;

/** Values posted by the registration and update forms. */
class AdminForm {

	static final int MIN_PASSWORD = 8;

	final String name;
	final String email;
	final String nic;
	final String phone;
	final String password;

	AdminForm(HttpServletRequest request) {
		name = trimmed(request, "name");
		email = trimmed(request, "email");
		nic = trimmed(request, "nic");
		phone = trimmed(request, "phone");
		String raw = request.getParameter("password");
		password = raw == null ? "" : raw;
	}

	/** Returns a message for the user, or null when the values are acceptable. */
	String validate(boolean passwordRequired) {
		if (name.isEmpty() || name.length() > 100) {
			return "Enter a user name of up to 100 characters.";
		}
		if (email.length() > 150 || !email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
			return "Enter a valid e-mail address.";
		}
		if (!nic.matches("[0-9]{9}[VvXx]|[0-9]{12}")) {
			return "Enter a valid NIC (9 digits and V/X, or 12 digits).";
		}
		if (!phone.matches("[0-9]{10}")) {
			return "Enter a 10-digit mobile number.";
		}
		if ((passwordRequired || !password.isEmpty()) && password.length() < MIN_PASSWORD) {
			return "Use a password of at least " + MIN_PASSWORD + " characters.";
		}
		return null;
	}

	private static String trimmed(HttpServletRequest request, String name) {
		String value = request.getParameter(name);
		return value == null ? "" : value.trim();
	}
}
