package com.college.app;

import java.util.Scanner;
import com.college.model.Student;
import com.college.service.StudentService;

public class MainApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Student Name:");
        String name = scanner.nextLine();
        

        System.out.println("Enter Age:");
        int age = scanner.nextInt();
        

        System.out.println("Enter Contact Number:");
        long contactNumber = scanner.nextLong();
        scanner.nextLine();
        

        System.out.println("Enter Student Id:");
        int studentId = scanner.nextInt();
        

        System.out.println("Enter Department:");
        String department = scanner.nextLine();
        scanner.nextLine();
        

        System.out.println("Enter Course Name:");
        String courseName = scanner.nextLine();
        

        System.out.println("Enter Course Fee:");
        double fee = scanner.nextDouble();
        

        Student student=new Student(studentId,department,courseName);
        student.setName(name);
        student.setAge(age);
        student.setContactNumber(contactNumber);
       
        System.out.println("------- Student Details -------");
        
        StudentService service = new StudentService();
        double finalFee = service.calculateDiscountedFee(fee, department);
        double Discount=fee-finalFee;
        
        student.displayStudentDetails();
        
        System.out.println("Original Fee: " + fee);
        System.out.println("Discount Applied: " +Discount );
        System.out.println("Final Payable Fee: " + finalFee);

        scanner.close();
    }
}




