//Railway Ticket Booking System 
package com.langfundamentals;

public class VandeExpress {

	//Instance Variables
	String passengerName1; 
	String passengerName2; 
	String passengerName3;
	int age1;  
	int age2; 
	int age3;
	
	String source;
	String destination;
	int numberOfTickets;

	//Static Variables
	static int totalTicketsBought;
	static double totalTicketAmount;
	static int price = 500; 
	//double ticketAmount;
	

	//this is Static Block
	{
		System.out.println("Welcome to Vande Express Thank you for choosing us"); 
		System.out.println();

	}

	//method to book ticket
	void bookTicket() { 
		//calculate ticket amount
		double ticketAmount = numberOfTickets * price;// 1000 == 2 *500  
		
		//update total tickets
		totalTicketsBought = totalTicketsBought+ numberOfTickets;// 2 == 0+2      5 == 2+3

		//update total amount 
		totalTicketAmount = totalTicketAmount + ticketAmount; //1000 == 0+1000    2500==1000+1500 
		
		//successful booking message
		//System.out.println("Your Booking is successful"); 
		//System.out.println();

	}

	//display booking details
	void displayBookingDetails() { 
		double ticketAmount = numberOfTickets * price;

	//	System.out.println("***********Pasanger Booking details*********************"); 
	//	System.out.println("1st Passenger Name is : "+passengerName1); 
	//	System.out.println("1st Passanger Age is : "+age1);   
	//	System.out.println("2nd Passenger Name is : "+passengerName2); 
	//	System.out.println("2nd Passanger Age is : "+age2);   
	//	System.out.println("3rd Passenger Name is : "+passengerName3); 
	//	System.out.println("3rd Passanger Age is : "+age3);  	
	//	System.out.println("Source and Destination :" +source+ " to "+destination );
		System.out.println("number of Tickets are   : " + numberOfTickets);//2  //3
		System.out.println("Your Total Ticket Amount is : " +ticketAmount);//1000  //1500 
	System.out.println();

	}

	static void ticketCounter() {
        System.out.println("************Overall Booking Details**********************" );
		System.out.println("Total Tickets Booked BY All Passangers : " +totalTicketsBought); 
		System.out.println("Total Amount Collected : "+totalTicketAmount);

	}

	public static void main(String[] args) { 
		
		//System.out.println("Welcome to Vande Express Thank you for choosing us"); 
		
		VandeExpress v1 = new VandeExpress(); 
		
		v1.passengerName1 = "Vaibhavi M"; 
		v1.age1 = 24;  
		v1.passengerName2 = "Pushpa k"; 
		v1.age2 = 40;
		v1.source = "Hyderabad"; 
		v1.destination = "Chennai"; 
		v1.numberOfTickets = 2;
		System.out.println("***********Pasanger Booking details*********************"); 
		System.out.println("1st Passenger Name is : "+v1.passengerName1); 
		System.out.println("1st Passanger Age is : "+v1.age1);   
		System.out.println("2nd Passenger Name is : "+v1.passengerName2); 
		System.out.println("2nd Passanger Age is : "+v1.age2);    	
		System.out.println("Source and Destination :" +v1.source+ " to "+v1.destination );
		//System.out.println("number of Tickets are   : " + v1.numberOfTickets);//2  //3
		//System.out.println("Your Total Ticket Amount is : " +v1.ticketAmount);//1000  //1500 
		System.out.println();
		v1.bookTicket(); 
		v1.displayBookingDetails();  
		System.out.println("Your Booking is successful");  
		System.out.println();

		
		
	 
		
		VandeExpress v2 = new VandeExpress(); 
		v2.passengerName1 = "Sunny M"; 
		v2.age1 = 26;  
		v2.passengerName2 = "Varun M"; 
		v2.age2 = 24;  
		v2.passengerName3 = "Suma M"; 
		v2.age3 = 40; 
		v2.source = "Mumbai"; 
		v2.destination = "Delhi"; 
		v2.numberOfTickets = 3;  
      	System.out.println("***********Pasanger Booking details*********************"); 
			System.out.println("1st Passenger Name is : "+v2.passengerName1); 
			System.out.println("1st Passanger Age is : "+v2.age1);   
			System.out.println("2nd Passenger Name is : "+v2.passengerName2); 
			System.out.println("2nd Passanger Age is : "+v2.age2);   
			System.out.println("3rd Passenger Name is : "+v2.passengerName3); 
			System.out.println("3rd Passanger Age is : "+v2.age3);  	
			System.out.println("Source and Destination :" +v2.source+ " to "+v2.destination );
			//System.out.println("number of Tickets are   : " + v2.numberOfTickets);//2  //3
			//System.out.println("Your Total Ticket Amount is : " +v2.ticketAmount);//1000  //1500 
			System.out.println();
		v2.bookTicket(); 
		v2.displayBookingDetails();  
		System.out.println("Your Booking is successful");  
		System.out.println();
		
       //display overall booking details 
	  VandeExpress.ticketCounter();
		
		
  
	}

}
