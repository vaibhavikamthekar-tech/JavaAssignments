package com.langfundamentals;

public class Courier {
     
	int courierId;
	String customerName; 
	String source;
	String destination;
	int weight;
	double deliveryAmount;  
	int numberofcouriers; 
	
	
	static int totalcouriers; 
	static int totalWeight; 
	static double totalAmountCollected;
	static int priceperkg = 100 ; 
	
	
	{
		System.out.println("Welcome to QuickShip Courier");
	} 
	
	void bookCourier() {
		deliveryAmount =  weight * priceperkg; 
		
		totalcouriers = numberofcouriers + totalcouriers;  
		
		totalWeight = totalWeight + weight; 
		
		totalAmountCollected = totalAmountCollected + deliveryAmount; 
		
		System.out.println("Your Booking is Succeswsful");
		
		
	} 
	
	void displayCourierDetails() { 
		
		System.out.println("***********Courier Details*********************"); 
		System.out.println("Courier Id is : "+courierId );
		System.out.println("Customer Name is : "+customerName); 
		System.out.println("Source Of The Courier: "+source); 
		System.out.println("Destination Of THe Courier : "+destination); 
		System.out.println("Prouct Weight is : "+weight+"kg"); 
		System.out.println("Delivery Amount is  : "+deliveryAmount); 
		System.out.println("Number of Curiers is :"+numberofcouriers);
		
	} 
	
	static void displayTodaysCollection() {  
		
		System.out.println("***********Todays All Over Courier Details****************");
		
		System.out.println("Total Couriers Booked : "+totalcouriers); 
		System.out.println("Total weight is : "+totalWeight+"kg"); 
		System.out.println("Total Amount Collected : "+totalAmountCollected);
	}
	
	
	
	
	public static void main(String[] args) { 
		
		Courier c1 = new Courier();
		c1. courierId =101;
		c1. customerName ="Vaibhavi" ;
		c1. source = "Mumbai";
		c1.destination ="Pune" ;
	
		c1. weight = 4;
//		c1.deliveryAmount = 200;  
	    c1. numberofcouriers = 2; 
	    
	    c1.bookCourier(); 
	    c1.displayCourierDetails(); 
	    
	    Courier c2 = new Courier(); 
	    c2. courierId =102;
		c2. customerName ="Shreya" ;
		c2. source = "Mumbai";
		c2.destination ="Nashik" ;
	
		c2. weight = 2;
//		c2.deliveryAmount = 500;  
	    c2. numberofcouriers = 3; 
	    
	    c2.bookCourier(); 
	    c2.displayCourierDetails(); 
	    
		Courier.displayTodaysCollection(); 
		
		
         
	}

}
