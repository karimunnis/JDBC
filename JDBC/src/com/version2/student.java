package com.version2;

public class student {
	private int id;
	private String name;
	private String dept;
	private double cgpa;
	public student(int id, String name, String dept, double cgpa) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.cgpa = cgpa;
	}
	public student(int d_id) {
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return id + " " +  name + " " +dept + " "+ cgpa;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public double getCgpa() {
		return cgpa;
	}
	public void setCgpa(double cgpa) {
		this.cgpa = cgpa;
	}
	
}
