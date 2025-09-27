package com.version1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class JDBCUpdateExampleTM {

	public static void main(String[] args) {
		
		Connection connection=null;
		try {
			Scanner sc=new Scanner(System.in);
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
			connection.setAutoCommit(false);
			
			System.out.println("Enter id:");
			int id=sc.nextInt();
			System.out.println("Enter name:");
			String name=sc.next();
			System.out.println("Enter dept:");
			String dept=sc.next();
			
			//get statement object e
			String query="update emp set name=?,dept=? where id=?";
			PreparedStatement statement=connection.prepareStatement(query);
			
			
			statement.setString(1, name);
			statement.setString(2, dept);
			statement.setInt(3, id);
			
			//Pass SQL queries to database
			int count = statement.executeUpdate();
			
			if(count!=0) {
				System.out.println("Do you want to commit ? Y:N");
				String choice=sc.next();
				if(choice.equals("Y")){
					 connection.commit();
					 System.out.println("Recorded updated Successfully..");	
				}
				else {
					connection.rollback();
					System.out.println("Rollback Successfully");
				}
						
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
