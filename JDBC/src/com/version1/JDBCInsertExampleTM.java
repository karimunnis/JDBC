package com.version1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class JDBCInsertExampleTM {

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
			
			//get statement object
			String query="insert into emp values(?,?,?)";
			PreparedStatement statement=connection.prepareStatement(query);
			
			statement.setInt(1, id);
			statement.setString(2, name);
			statement.setString(3, dept);
			
			//Pass SQL queries to database
			int count = statement.executeUpdate();
			
//			if(count!=0) {
//				
//				connection.commit();
//				
//				System.out.println("Recorded inserted Successfully..");	
//			}
//			else {
//				connection.rollback();
//			}
			
			if(count!=0) {
				System.out.println("Do you want to commit ? Y:N");
				String choice=sc.next();
				if(choice.equals("Y")){
					 connection.commit();
					 System.out.println("Recorded inserted Successfully..");	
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
