package com.oops.vehicle;

public class Car extends Vehicle{  
	
	
	void wheels() {
		System.out.println("Car is also known as Fourwheeler because every car has compulsary four wheels ");
	} 
	
	void color(){
		System.out.println("There are multiple colors available in cars");
	} 

	void seets() {
		System.out.println("4 seeter , 5 seeter, 7 seeter and 12 seeter care available");
	}
	public static void main(String[] args) { 
		
		Car c1 = new Car(); 
		System.out.println("This is Car information :"); 
		
		c1.name= "Mahindra Thar Rox"; 
		c1.maxSpeed =200;  
		
		System.out.println("Car name : "+c1.name);
		System.out.println("Thar Max Speed is : "+c1.maxSpeed);
		
		c1.start();
		c1.stop();
		c1.gear(); 
		c1.wheels();
		c1.color();
		c1.seets();
        
	}

}
