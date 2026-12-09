package com.oops.abstraction.abstractclass;

public class Car extends Vehicle { 
	
	//No-arg constructor in class
	Car(){
		System.out.println("No-arg constructor called from car");
	} 
	
	//we can write constructor in class
	Car(String brand){
		super(brand);
	} 
	
	//we can also write normal methods in the class 
	public void move() {
		System.out.println("Car is moving on four wheels");
	}
	
	@Override
	public void navigate(String location) {
		System.out.println("Navigating to " + location);
		
	}

	@Override
	public void getCurrentLocation() {
		System.out.println("Current location : Hyderabad");
		
	}

	@Override
	public void calculateDistance(String source, String destination) {
		System.out.println("Calculating distance from " + source + "to" +destination);
		
	} 
	
	@Override
	public void findNearbyPlaces(String location) {     
		System.out.println("finding nearbay places around " + location);
		
	} 
	
	
}
