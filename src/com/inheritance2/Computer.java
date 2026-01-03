package com.inheritance2;

public class Computer {
	String brandName;
	public String getBrand() {
		return brandName;
	}
	public void setBrand(String brandName) {
		this.brandName=brandName;
		
	}
	public void showBrand() {
		System.out.println("Brand Name : "+brandName);
	}

}