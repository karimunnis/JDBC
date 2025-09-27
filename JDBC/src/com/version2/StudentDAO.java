package com.version2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentDAO {
	Connection connection=null;

	public void saveStudent(student obj) {
		try {
			
			connection=ConnectionManager.getConnection();
			connection.setAutoCommit(false);
			String query="insert into student values(?,?,?,?)";
			PreparedStatement statement=connection.prepareStatement(query);
			statement.setInt(1, obj.getId());
			statement.setString(2, obj.getName());
			statement.setString(3, obj.getDept());
			statement.setDouble(4, obj.getCgpa());
			
			int count= statement.executeUpdate();
			
			if(count !=0) {
				System.out.println("Student added successfully....");
				connection.commit();
				connection.close();
			}
			else {
				connection.rollback();
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}
   //updateStudent
	public void updateStudent(student obj) {
      try {
			
			connection=ConnectionManager.getConnection();
			connection.setAutoCommit(false);
			String query="update student set name=?,dept=?,cgpa=? where id=?";
			PreparedStatement statement=connection.prepareStatement(query);
			
			statement.setString(1, obj.getName());
			statement.setString(2, obj.getDept());
			statement.setDouble(3, obj.getCgpa());
			statement.setInt(4, obj.getId());
			
			
			int count= statement.executeUpdate();
			
			if(count !=0) {
				System.out.println("Student updated successfully....");
				connection.commit();
				connection.close();
			}
			else {
				connection.rollback();
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
	}
	public void deleteStudent(int d_id) {
    
		 try {
				
				connection=ConnectionManager.getConnection();
				connection.setAutoCommit(false);
				String query="delete from student where id=?";
				PreparedStatement statement=connection.prepareStatement(query);
				
				
				statement.setInt(1,d_id);
				
				
				int count= statement.executeUpdate();
				
				if(count !=0) {
					System.out.println("Student deleted successfully....");
					connection.commit();
					connection.close();
				}
				else {
					connection.rollback();
				}
				
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
		
	}
	
 
}

	public void getAllStudent() {
		try {
			
			connection=ConnectionManager.getConnection();
			connection.setAutoCommit(false);
			String query="select * from student ";
			PreparedStatement statement=connection.prepareStatement(query);
	
			var rs= statement.executeQuery();
			
			while(rs.next()) {
				int id=rs.getInt("id");
				String name=rs.getString("name");
				String dept=rs.getString("dept");
				Double cgpa=rs.getDouble("cgpa");
				System.out.println(id + "\t" + name + "\t" + dept + "\t" + cgpa);
				
			}
		
			connection.commit();
			connection.close();
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
	
      }
		
	}
	public void getStudent(int s_id) {
		
        try {
			connection=ConnectionManager.getConnection();
			connection.setAutoCommit(false);
			String query="select * from student where id=?";
			PreparedStatement statement=connection.prepareStatement(query);
	        statement.setInt(1, s_id);
			var rs= statement.executeQuery();
			
			if(rs.next()) {
				System.out.println("Id:"+rs.getInt("id"));
				System.out.println("name:"+rs.getString("name"));
				System.out.println("dept:"+rs.getString("dept"));
				System.out.println("cgpa:"+rs.getDouble("cgpa"));
			    }
				else {
					
				System.out.println("student not found with Id");
				
			}
		
			connection.commit();
			connection.close();
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
	
      }
		
	}
}
