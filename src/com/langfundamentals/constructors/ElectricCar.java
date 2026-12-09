package com.langfundamentals.constructors;

class Vehiclee {
	String type;

	public Vehiclee(String type) {
		this.type = type;
	}
}

class Carr extends Vehiclee {

	String brand;
	double price;

	public Carr(String type, String brand, double price) {
		super(type);
		this.brand = brand;
		this.price = price; 
	  
		
	}
    
	void display() { 
		
		System.out.println("Car Brand : "+brand); 
		System.out.println("Car Price : "+price);
	}
}

public class ElectricCar extends Carr {

	double batteryCapacity;
    
	public ElectricCar(String type, String brand, double price, double batteryCapacity) {
		super(type, brand, price);
		this.batteryCapacity = batteryCapacity;

	}

	void display() {
		System.out.println("-------------Car Deatils---------------");
		System.out.println("Car Type : " + type);
		System.out.println("Car Brand : " + brand);
		System.out.println("Car Price : " + price);
		System.out.println("Car Battery Capacity : " + batteryCapacity);
	}

	public static void main(String[] args) {

		ElectricCar e2 = new ElectricCar("electric", "TATA", 50000.0, 300);
         e2.display(); 
         Carr c=new Carr("car","m15",12000.00);
         c.display();
         
         //ElectricCar e3 = new ElectricCar()
	}

}
