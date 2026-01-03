package com.college.model;


    public class Student extends Person {
		 private int studentId;
		 private String dept;
		 private String courseName;
		 
	 public Student( int studentId, String dept, String courseName) {

			this.studentId = studentId;
			this.dept = dept;
			this.courseName = courseName;
		 }

	 public int getStudentId() {
		 return studentId;
	 }

	 public void setStudentId(int studentId) {
		 this.studentId = studentId;
	 }

	 public String getDept() {
		 return dept;
	 }

	 public void setDept(String dept) {
		 this.dept = dept;
	 }

	 public String getCourseName() {
		 return courseName;
	 }

	 public void setCourseName(String courseName) {
		 this.courseName = courseName;
	 }
	 
	 public void displayStudentDetails() {
		 System.out.println("name : "+getName());
		 System.out.println(" age : "+getAge());
		 System.out.println("contact number : "+getContactNumber());
		 
		 System.out.println("student id : "+studentId);
		 System.out.println("student department : "+dept);
		 System.out.println("student course name : "+courseName);
	 }
		 
	}


