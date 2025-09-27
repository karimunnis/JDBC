package com.version2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {
	
	public static Connection getConnection() throws SQLException, ClassNotFoundException {
		String driver="com.mysql.cj.jdbc.Driver";
		String url="jdbc:mysql://localhost:3306/JDBC";
		String username="root";
		String password="Root";
		Class.forName(driver);
		Connection connection=DriverManager.getConnection(url, username, password);
		return connection;
		
	}

}
