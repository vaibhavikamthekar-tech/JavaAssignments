package com.oops.abstraction.abstractclass;

public class VehicleDemo {

	public static void main(String[] args) {
		
		//Cannot instantiate the type vehicle
		//Vehicle v1 = new Vehicle();
		
		//with child object child reference we can execute both parent and child
		Vehicle c = new Car();
		
		c.calculateDistance("HYD", "VJD");
        c.move();  
        
       Bike b = new Bike(); 
        b.calculateDistance("Banglore", "HYD");
        b.move(); 
        
        
        
        
	}

}
