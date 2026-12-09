package com.oops.abstraction.abstractclass;

public  abstract class Vehicle implements GPS {

	//No-arg constructor
    Vehicle() {
		System.out.println("no arg constructor called from vehicle");
	} 
	
	//Constructor
	public Vehicle(String brand) {
		System.out.println("One arg constructor called");
	} 
	
	//instance method  
	void move() {
		System.out.println("Move method called");
	} 
	
	//static method 
	static void welcome () {
		System.out.println("Static Welcom method called");
	}

	@Override
	public void navigate(String location) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void getCurrentLocation() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void calculateDistance(String source, String destination) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void findNearbyPlaces(String location) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void estimateArrivalTime(int distance) {
		// TODO Auto-generated method stub
		
	}

}
