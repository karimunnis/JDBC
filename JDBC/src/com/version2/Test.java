package com.version2;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
	 StudentDAO dao=new StudentDAO();
	 Scanner scanner=new Scanner(System.in);
	 while(true) {
		 System.out.println("1.Insert Student"); 
		 System.out.println("2.Update Student"); 
		 System.out.println("3.Delete Student"); 
		 System.out.println("4.Get All Students"); 
		 System.out.println("5.Search Students"); 
		 System.out.println("6.Exit"); 
		 int choice=scanner.nextInt();
		 switch(choice) {
		      case 1:
		    	   System.out.println("Enter id:");
		    	   int id=scanner.nextInt();
		    	   System.out.println("Enter name:");
		    	   String name=scanner.next();
		    	   System.out.println("Enter dept:");
		    	   String dept=scanner.next();
		    	   System.out.println("Enter cgpa:");
		    	   double cgpa=scanner.nextDouble();
		    	   student obj = new student(id,name,dept,cgpa);
		    	   dao.saveStudent(obj);
		    	   break;
		      case 2:
		    	   System.out.println("Enter id:");
		    	   int u_id=scanner.nextInt();
		    	   System.out.println("Enter name:");
		    	   String u_name=scanner.next();
		    	   System.out.println("Enter dept:");
		    	   String u_dept=scanner.next();
		    	   System.out.println("Enter cgpa:");
		    	   double u_cgpa=scanner.nextDouble();
		    	   student u_obj = new student(u_id,u_name,u_dept,u_cgpa);
		    	   dao.updateStudent(u_obj);
		    	   break;
		      case 3:
		    	   System.out.println("Enter id:");
		    	   int d_id=scanner.nextInt();
		    	   dao.deleteStudent(d_id);
		      case 4:
		    	  dao.getAllStudent();
		    	  break;
		      case 5:
		    	   System.out.println("Enter id:");
		    	   int s_id=scanner.nextInt();
		    	   dao.getStudent(s_id);
		    	   break;
		      case 6:
		    	  scanner.close();
		    	  System.exit(0);
		    	  break;
		    	  default:
		    		  System.out.println("please enter valid choice");
		    		  break;
		 }
	 }

	}

}
