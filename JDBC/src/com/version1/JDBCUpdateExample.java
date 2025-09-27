package com.version1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCUpdateExample {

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
			String query="update emp set name='smiley',dept='python' where id=103";
			int count = statement.executeUpdate(query);
			if(count!=0) {
				System.out.println("Recorded updated Successfully..");	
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
