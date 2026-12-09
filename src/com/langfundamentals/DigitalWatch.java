package com.langfundamentals;

public class DigitalWatch { 
	
	String brandName; 
	String watchType; 
    int hour ; 
    int minutes; 
	short seconds; 
	double price; 
	
	void displayTime(){
		//int time = 1;
		System.out.println("Display Updated Time : "+hour+":"+minutes+":"+seconds); 
		
	}  
	
	void displayWatchDetails(){ 
		System.out.println("**************Watch Details****************"); 
		System.out.println("Brand Name :"+brandName); 
		System.out.println("Watch Type is : "+watchType); 
		System.out.println("Hour : "+hour); 
		System.out.println("Minute :"+minutes); 
		System.out.println("Second : "+seconds); 
		System.out.println("Price : "+price);  
		
	} 
	
	static void updatedHrsAndMin() { 
		 int hour = 1; 
		 int minutes =5; 
		System.out.println("Hour is Update With :"+hour+"hr");
		System.out.println("minute is Update With :"+minutes+"min");

	}
	
	void updateHour() {  
		//int hour = 1;
		//System.out.println("Hour is Update With :"+hour+"hr");
        hour = hour + 1; 
		
	} 
	
	void updateMinute() { 
		//System.out.println("minute is Update With :"+minutes+"min");
        minutes = minutes +5;
	
	}
	

	public static void main(String[] args) { 
		
		DigitalWatch d1 = new DigitalWatch();
		d1.brandName = "Rolex"; 
		d1.watchType="Analog Watch"; 
		d1.hour = 01;
		d1.minutes = 05;
	    d1.seconds =00; 
	    d1.price = 20000; 
	    d1.displayWatchDetails(); 
	    d1.displayTime();
	    d1.updateHour();
	    d1.updateMinute(); 
	    updatedHrsAndMin(); 
		d1.displayTime();
		
		DigitalWatch d2 = new DigitalWatch();
		d2.brandName = "Titan"; 
		d2.watchType="Analog Watch"; 
		d2.hour = 03;
		d2.minutes =10;
	    d2.seconds = 00; 
	    d2.price = 30000; 
	    d2.displayWatchDetails(); 
	    d2.displayTime();
	    d2.updateHour();
	    d2.updateMinute(); 
	    updatedHrsAndMin(); 

	    d2.displayTime();
		

	}

}
