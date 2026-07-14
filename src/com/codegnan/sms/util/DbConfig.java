package com.codegnan.sms.util;

/**
 * DbConfig — holds database connection constants in one place. Edit these four
 * values to match your local MySQL setup. Package : com.codegnan.jdbc.util
 */
public class DbConfig {

	public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	public static final String URL = "jdbc:mysql://localhost:3306/jfs2vsp?useSSL=false&serverTimezone=UTC";
	public static final String USER = "root";
	public static final String PWD = "root";

	private DbConfig() {
		// utility class — no instances
	}
}
