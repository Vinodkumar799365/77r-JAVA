package com.inheritance.one;
	
	class Car extends Vehicle {
		
		public void speed() {
			System.out.println("car is moving with 80kmph speed");
		}
		

	public static void main(String[] args) {
		Car c=new Car();
		c.run();
		c.speed();
	}

}