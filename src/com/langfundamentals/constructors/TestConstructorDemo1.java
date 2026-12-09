package com.langfundamentals.constructors;

//Parent class, Base class, super class
class Vehicle{
	
	String model = "Nexon"; 
	String brand = "Tata";
	double price = 150000.00 ;
	
 }

//child class, Derived class, Sub class
class Car extends Vehicle{   
	
	String model = "Seltos"; 
	String brand = "Kia";
	double prerice = 2500000.00;
	
	void show() {  
		System.out.println("Show method called");
		System.out.println("Car model is : "+super.model); 
        System.out.println("Car brand is : "+super.brand); 
        System.out.println("Car price is : "+super.price);
		
	} 
	
	void carInfo() { 
		System.out.println("carInfo method called");
		System.out.println("Car model is : "+this.model); 
        System.out.println("Car brand is : "+this.brand); 
        System.out.println("Car price is : "+this.price);
		
	}
			
}	

//Driver Class
public class TestConstructorDemo1 { 
	public static void main(String[] args) {
        System.out.println("Main method started"); 
        
        Car c1 = new Car();
        c1.show(); 
        c1.carInfo();
       
        System.out.println();
        
        System.out.println("Main method ended");
	}

}
