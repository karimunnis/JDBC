package com.version1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCSelectExample {

	public static void main(String[] args) {
		
		Connection connection=null;
		try {
			//Loading the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Establish the connection
			String url="jdbc:mysql://localhost:3306/test";
			String username="root";
			String password="Root";
			
			connection= DriverManager.getConnection(url, username, password);
			if(connection != null) {
				System.out.println("connected");
				
			}
			
			//get Statement object
			Statement statement=connection.createStatement();
			//Pass SQL Queries to the Database
			String query= "select * from emp";
			ResultSet set = statement.executeQuery(query);
			while(set.next()) {
				System.out.println(set.getInt(1)+" "+set.getString(2)+" "+set.getString(3)+" ");
			}
			
		   }
		  catch(ClassNotFoundException e) {
			System.out.println(e);
		  }
		  catch(SQLException e) {
			System.out.println(e);
		  }
		
		finally {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
