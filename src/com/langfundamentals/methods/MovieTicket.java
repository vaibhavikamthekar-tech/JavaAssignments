package com.langfundamentals.methods;

public class MovieTicket { 
	
	String movieName;
	int seatNumber;
	String booked; 
	
	static String theatreName; 
	
	void bookTicket() {
	     booked ="booked";
	} 
	
	void cancelTicket() {
		booked="cancelled";
	} 
	
	void displayTicketDetails() { 
		System.out.println("Movie Name : " +movieName); 
		System.out.println("Seat Number: " +seatNumber); 
		System.out.println("Booking Status : "+booked); 
		System.out.println("Theater Name  : "+theatreName); 
		
		
	} 
	
	static void displayTheaterName(String newName) {
		theatreName = newName;
	} 
	
	static void displayTheaterName() {
		System.out.println("TheatreName : "+theatreName);
	}
		 

	public static void main(String[] args) {
      
		MovieTicket m1 = new MovieTicket(); 
		m1.movieName = "Ma Inti Bangaram"; 
		m1.seatNumber = 22; 
		
		
		MovieTicket m2 = new MovieTicket(); 
		m2.movieName = "Bahubali"; 
		m2.seatNumber= 10;  
		
		System.out.println("Before Booking"); 
		m1.displayTicketDetails();
		m2.displayTicketDetails();  
		
		m1.bookTicket();
		m2.cancelTicket(); 
		
		MovieTicket.displayTheaterName("PVR") ;
		
		System.out.println("________________________________________________________________");
		System.out.println("After Changing"); 
		m1.displayTicketDetails(); 
		m2.displayTicketDetails(); 
		
		MovieTicket.displayTheaterName();
		
		
		
		
		
	}

}
