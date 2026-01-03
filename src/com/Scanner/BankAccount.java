package com.Scanner;

import java.util.Scanner;

public class BankAccount {

	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("enter your name : ");
	    String name=scanner.next();
	    
	    System.out.println("enter your Address : ");
	    String Address=scanner.next();
	    
	    System.out.println("enter your number : ");
	    long phoneNumber=scanner.nextLong();
	    
	    System.out.println("enter your balance : ");
	    double balance=scanner.nextDouble();
	    
	    BankApplication account=new BankApplication(name,Address,phoneNumber,balance);
	    
	    int option;
	    
	    do {
	    	System.out.println("**** Select an Option from Below ****");
	    	System.out.println("withdraw");
	    	System.out.println("Deposite");
	    	System.out.println("Show balance");
	    	System.out.println("Exit");
	    	System.out.println("enter your option [1-4]");
	    	
	    	option=scanner.nextInt();
	    	 switch (option) {
             case 1:
                 System.out.print("Enter your withdrawal amount: ");
                 double withdrawAmount = scanner.nextDouble();
                 account.withdraw(withdrawAmount);
                 break;

             case 2:
                 System.out.print("Enter your deposit amount: ");
                 double depositAmount = scanner.nextDouble();
                 account.deposit(depositAmount);
                 break;

             case 3:
                 account.showBalance();
                 break;

             case 4:
                 System.out.println("Thank You!");
                 break;

             default:
                 System.out.println("Invalid option");
         }

     } while (option != 4);
	    
	    scanner.close();

	}

}
