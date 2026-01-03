package com.inheritance.one;

public class Employee {
	double salary=50000;
}
	
	class Manager extends Employee{
		double bonus=20000;
		
		public static void main(String [] args) {
			Manager m=new Manager();
			double total=m.salary+m.bonus;
			System.out.println("total salary : "+total);
		}
	
	}


