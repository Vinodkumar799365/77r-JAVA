package com.inheritance2;

public class Laptop extends Computer{
	String modelName;
	public String getModel() {
		return modelName;
	
	}
	
	public void setModel(String modelName) {
		this.modelName=modelName;
		showBrand();
		showModel();
	}
	public void showModel() {
		System.out.println("model Name : "+modelName);
		
	}

	public static void main(String[] args) {
		Laptop z=new Laptop();
		z.setBrand("dell");
		z.setModel("xps 15");
		

	}

}
