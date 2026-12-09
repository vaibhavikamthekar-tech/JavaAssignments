package com.langfundamentals.constructors;

public class Car0 { 
	
	String name;
	String brand;
	String color;
	double price;
	int year; 
	
	//No-arg constructor called
	private Car0() {
		System.out.println("No Arg Constructor called");
	} 
	
	public Car0(String name, String brand,String color) {
		System.out.println("Three-Arg constructor called"); 
		this.name = name;
		this.brand = brand;
		this.color = color;
	} 
	
	protected Car0(String name, String brand,String color, double price, int year) {
		System.out.println("Five-Arg constructor called");
		this.name = name;
		this.brand = brand;
		this.color = color; 
		this.price = price; 
		this.year = year; 
		
	} 
	
	void show() {
		System.out.println(name); 
		System.out.println(brand); 
		System.out.println(color); 
		System.out.println(price); 
		System.out.println(year);
	}

	public static void main(String[] args) {
      System.out.println("Main method started"); 
      
      //Object Created with no-arg constructor
      Car0 c1 = new Car0();//Calling the no-arg constructor  
      c1.show(); 
      
      //Object created with three-arg constructor
      Car0 c2 = new Car0("Seltos","Kia","White"); 
      c2.show();
     
      //Object created with five-arg constructor
      Car0 c3 = new Car0("Yahama","Honda","Black",800000,6) ;
    	 c3.show();
      
      
      
      
	}

}
