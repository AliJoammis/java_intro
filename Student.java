package com.mst.java_intro;

public class Student {
	private int studentId;
	private String name;
	private double grade;
	//-------------------------------------------------------------#########Constructors###########---------------------------------------------------------------------------
	Student(String name, double grade){
		setName(name);
		setGrade(grade);
	}
	
	//-------------------------------------------------------------#########getters & setters###########---------------------------------------------------------------------------
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getGrade() {
		return grade;
	}
	public void setGrade(double grade) {
		if(grade >= 0 && grade <=100)
			this.grade = grade;
		
	}

	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	
	//-------------------------------------------------------------#########Functions###########---------------------------------------------------------------------------
	
	public boolean isPassing() {
		return grade>=60;
	}
	
	public String toString() {
		return "Student name is: "+name+"\nGrade is: "+grade+"\nPassing Status: "+isPassing();
	}
	
	
	

}
