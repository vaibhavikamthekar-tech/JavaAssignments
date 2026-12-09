package com.oops.vehicle;

public class Truck extends Vehicle{ 
	
	void wheels() {
		System.out.println("There are 6 wheeler, 8 wheeler trucks available ");
	} 
	
	void loads() { 
		System.out.println("Generally Trucks are uses to carry the loads and carry the Goods");
	}

	public static void main(String[] args) {
      
		Truck t1 = new Truck(); 
		System.out.println("This is Truck Information : ");  
		
		t1.name ="Icher";  
		t1.maxSpeed =120;
		System.out.println("Car Name : "+t1.name); 
		System.out.println("Max Speed of Icher : "+t1.maxSpeed);
		
		t1.start();
		t1.stop();
		t1.gear();  
		t1.wheels();
		t1.loads();
	}

}
