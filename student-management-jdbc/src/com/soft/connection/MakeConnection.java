package com.soft.connection;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class MakeConnection {

	public static Connection makeConnection() {
		Properties p = new Properties();
		
		try (FileInputStream in = new FileInputStream("db.properties")) {
			p.load(in);
			Class.forName(p.getProperty("db.driver", "com.mysql.cj.jdbc.Driver"));
			return DriverManager.getConnection(
					p.getProperty("db.url"), p.getProperty("db.user"), p.getProperty("db.pass"));
		} catch (IOException | ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
