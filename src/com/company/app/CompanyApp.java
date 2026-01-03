package com.company.app;

import com.company.hr.Employee;
import com.company.admin.Department;

public class CompanyApp {
	public static void main(String [] args ) {
		Employee employee=new Employee();
		employee.setId(12);
		employee.setName("divya sree");
		employee.setSalary(150000);
		
		Department dept=new Department();
		dept.setDeptId(18);
		dept.setName("marvel");
		
		employee.showEmployeeData();
		System.out.println("-----------------------------");
		dept.showDepartmentData();
		
		
	}
	

}
