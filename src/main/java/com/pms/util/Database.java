package com.pms.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Opens database connections. Settings come from the DB_URL, DB_USER and
 * DB_PASSWORD environment variables, or from db.properties on the classpath.
 */
public final class Database {

	private static final Properties FILE = loadFile();

	private Database() {
	}

	public static Connection getConnection() throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			throw new SQLException("MySQL JDBC driver is missing", e);
		}
		return DriverManager.getConnection(
				setting("DB_URL", "db.url"),
				setting("DB_USER", "db.user"),
				setting("DB_PASSWORD", "db.password"));
	}

	private static String setting(String envName, String key) throws SQLException {
		String value = System.getenv(envName);
		if (value == null) {
			value = FILE.getProperty(key);
		}
		if (value == null) {
			throw new SQLException("Database setting missing: set " + envName
					+ " or " + key + " in db.properties");
		}
		return value;
	}

	private static Properties loadFile() {
		Properties properties = new Properties();
		try (InputStream in = Database.class.getResourceAsStream("/db.properties")) {
			if (in != null) {
				properties.load(in);
			}
		} catch (IOException e) {
			throw new ExceptionInInitializerError(e);
		}
		return properties;
	}
}
