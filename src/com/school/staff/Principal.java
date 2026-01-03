package com.school.staff;

public class Principal {
	
	private String principalName;
	private int experienceYears;
	
	public void setPrincipalName(String principalName) {
		this.principalName=principalName;
	}
	
	public void setExperience(int experienceYears) {
		this.experienceYears=experienceYears;
	}
	
	public String getPrincipalName() {
		return principalName;
	}
	
	public int getExperience() {
		return experienceYears;
	}
	
	public void showPrincipalInfo() {
		
		System.out.println("principalName :"+principalName);
		System.out.println("experienceyears :"+experienceYears);
	}

}
