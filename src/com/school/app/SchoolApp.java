package com.school.app;

import com.school.management.School;
import com.school.staff.Principal;

public class SchoolApp {
	
	public static void main(String [] args ) {
		School school=new School();
		school.setName("gwen stacy");
		school.setLocation("USA");
		
		Principal principal=new Principal();
		principal.setPrincipalName("Anand Vasiraju");
		principal.setExperience(15);
		
		school.showSchoolInfo();
		System.out.println();
		principal.showPrincipalInfo();
	}
	

}
