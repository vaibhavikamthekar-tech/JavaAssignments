package com.langfundamentals.constructors;
//Constructor chaining Example 
//With This()
public class Bike1 { 
	
	String model;
	String brand;
	double price;
	String color;
	int year; 
	
	
	Bike1(){ 
	this("Unknown");
	 System.out.println("Default Constructor called");	
	}  
	
	Bike1(String model){ 
	 this(model,"Unknown");
     System.out.println("one-arg constructor called"); 
     
	} 

	Bike1(String model,String brand){ 
	 this(model,brand,0);
	 System.out.println("Two arg constructor called"); 
		
	}

	Bike1(String model, String brand, double price){
	 this(model,brand,price,"white");
	 System.out.println("Three arg Constructor called");
	}  
	
	Bike1(String model, String brand, double price, String color){ 
		this(model,brand,price,color,0);
		System.out.println("Four arg constructor called");
	} 
	 
	Bike1(String model, String brand, double price, String color,int year){ 
		
		System.out.println("five arg constructor called"); 
		this.model= model;
		this.brand = brand;
		this.price = price;
		this.color = color; 
		this.year = year;
	} 
	 
	
	void show() {
		System.out.println("Bike Model : "+model); 
		System.out.println("Bike brand : "+brand); 
		System.out.println("Bike Price : "+price);  
		System.out.println("Bike color : "+color); 
		System.out.println("Bike year : "+year);
		System.out.println("********************************************");
	}
  
	public static void main(String[] args) {
    System.out.println("Main method started "); 
    
    Bike1 b1 = new Bike1();//Constructor calling with no-arg constructor 
    b1.show();
    
   Bike1 b2 = new Bike1("Vaibhavi");// Constructor calling with one-arg constructor 
   b2.show();   
    
   Bike1 b3 = new Bike1("Divya","Suzuki");
   b3.show();
    
   Bike1 b4 = new Bike1("Shravya","Honda",400000); 
   b4.show(); 
   
  
   Bike1 b5 = new Bike1("Pihu","Duke",8000000,"Pink");
   b5.show(); 
   
   Bike1 b6 = new Bike1("Janhvi","Jupiter",50000,"Black",4);
   b6.show();
    
	}

}
