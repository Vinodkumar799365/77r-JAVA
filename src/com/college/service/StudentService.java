package com.college.service;

public class StudentService {

	    public double calculateDiscountedFee(double fee, String department) {
	        if (department.equals("IT")) {
	            return fee - (fee * 0.10);
	        }
	        return fee;
	    }
	}


//
//
//package com.college.service;
//
//public class StudentService {
//
//    public double calculateDiscountedFee(double fee, double discountPercent) {
//        double discountAmount = (fee * discountPercent) / 100;
//        return fee - discountAmount;
//    }
//}
