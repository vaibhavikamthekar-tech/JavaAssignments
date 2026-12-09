package com.langfundamentals.constructors;

public class Bike { 
	
	String brand;
	String model;
	String color;
	double price; 
	
	Bike(){ 
		this("Java");
		System.out.println("********************No arg constructor called****************************"); 
	
	}  
	
	Bike(String brand){ 
		this(brand,"Python");
		System.out.println("*********************One arg constructer called********************"); 
		
	}  
	
	Bike(String brand, String model){ 
		this(brand, model,"Black");
		System.out.println("************************Two arg constructor called*********************");  
		
	} 
	
	Bike(String brand, String model, String color){ 
		this(brand, model,color,300000);
		System.out.println("********************Three arg constructor called********************11"); 
		
	}
	 
	
	Bike(String brand, String model, String color, double price){
		System.out.println("*************************Four arg constructor called******************"); 
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.price = price;
	}
	
	


	public static void main(String[] args) { 
	  System.out.println("************Main method started***************");  
	  
	  Bike b1 = new Bike(); 
	  b1.show(); 
	  
	  Bike b2 = new Bike("Royal enfild");  
	  b2.show();
			  
	  Bike b3 = new Bike("Hero", "Honda");
	  b3.show();  
	  
	  Bike b4 = new Bike("Splender","Jawa","blue");
	  b4.show(); 
	  
	  Bike b5 = new Bike("Activa","Ts","white" ,200000);
	  b5.show();
	  
	  
	  System.out.println("***********Main method ended*****************");
    
	} 
	
	void show() {
		System.out.println("Show method called"); 
		System.out.println("Bike brand is : "+ brand);  
		System.out.println("Bike model is : "+ model); 
		System.out.println("Bike colour is :" + color);  
		System.out.println("Bike price is : "+price); 
		
		
		
	}

}
