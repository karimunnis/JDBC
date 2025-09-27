package com.version1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCRSMetaDataExample {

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
			ResultSetMetaData metadata=set.getMetaData();
			
//			System.out.println(metadata.getColumnCount());
//			System.out.println(metadata.getColumnName(1));
//			System.out.println(metadata.getColumnName(2));
//			System.out.println(metadata.getColumnName(3));
//			
//			System.out.println(metadata.getColumnTypeName(1));
//			System.out.println(metadata.getColumnTypeName(2));
//			System.out.println(metadata.getColumnTypeName(3));
			
			int count=metadata.getColumnCount();

			System.out.println(count);
			for(int i=1;i<=count;i++) {
				System.out.println(metadata.getColumnName(i)+" "+metadata.getColumnTypeName(i));
			}
//			while(set.next()) {
//				System.out.println(set.getInt(1)+" "+set.getString(2)+" "+set.getString(3)+" ");
//			}
			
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
