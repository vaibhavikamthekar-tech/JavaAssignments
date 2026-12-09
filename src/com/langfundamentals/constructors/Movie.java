package com.langfundamentals.constructors;

public class Movie { 
	
	String movieName;
	double  budget;
	String hero; 
	
	Movie(String movieName, double budget, String hero){
		this.movieName = movieName;
		this.budget = budget;
		this.hero = hero;
		
	}

	public Movie(String movieName, Movie m1) { 
		
		this.movieName = movieName;
		this.budget = m1.budget;
		this.hero = m1.hero;
	}

	public static void main(String[] args) { 
		
		Movie m1 = new Movie("Irumudi", 500000000, "Ravi Teja");
		m1.display(); 
		
		Movie m2 = new Movie("Bahubali", m1);
		m2.display();
       
	} 
	
	void display() {
		System.out.println(movieName); 
		System.out.println(budget); 
		System.out.println(hero);
	}

}
