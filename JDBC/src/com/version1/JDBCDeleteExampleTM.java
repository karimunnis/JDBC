package com.version1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class JDBCDeleteExampleTM {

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
			
			//get statement object e
			String query="delete from  emp where id=?";
			PreparedStatement statement=connection.prepareStatement(query);
			
			statement.setInt(1, id);
			
			//Pass SQL queries to database
			int count = statement.executeUpdate();
			if(count!=0) {
				System.out.println("Do you want to commit ? Y:N");
				String choice=sc.next();
				if(choice.equals("Y")){
					 connection.commit();
					 System.out.println("Recorded deleted Successfully..");	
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
