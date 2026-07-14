package com.codegnan.sms.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DbConnection — single, dedicated place that opens JDBC connections. Every DAO
 * calls DbConnection.getConnection() instead of talking to DriverManager
 * directly, so the connection logic lives in one file. Package :
 * com.codegnan.jdbc.util
 */
public class DbConnection {

	// Driver is loaded exactly once, when this class is first used.
	static {
		try {
			Class.forName(DbConfig.DRIVER);
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("MySQL JDBC driver not found on classpath: " + DbConfig.DRIVER, e);
		}
	}

	private DbConnection() {
		// utility class — no instances
	}

	/**
	 * Opens and returns a brand-new Connection using the settings in DbConfig.
	 * Callers are responsible for closing it (use try-with-resources).
	 */
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(DbConfig.URL, DbConfig.USER, DbConfig.PWD);
	}
}
