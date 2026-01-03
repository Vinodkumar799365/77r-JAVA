package com.company.admin;

public class Department {
	
	private String deptName;
	private int deptId;
	
	public void setName(String deptName) {
		this.deptName=deptName;
	}
	
	public void setDeptId(int deptId) {
		this.deptId=deptId;
	}
	
	public String getName() {
		return deptName;
	}
	
	public int getDeptId() {
		return deptId;
	}
	
	public void showDepartmentData() {
		System.out.println("department id :"+deptId);
		System.out.println("department Name :"+deptName);
	}


}
