package com.langfundamentals.constructors;

//We Creates No arg constructor even we have default constructor because instead of JVM provide default values to instance data 
//we can provide default data b using no-arg constructor
public class Student1 {
    
	//instance variable declared
	int sid ; 
	String sname; 
	String city ="Hyderabad" ;
	
	//No-Arg Constructor
	Student1(){
		System.out.println("This is No Arg Constructor"); 
		sid = 101; 
		sname = "Unknown"; 
		
	} 
	
	//Parameterized Constructor 
	Student1(int sid , String sname){
		System.out.println("This is Parameterized Constructor"); 
		this.sid = sid; 
	    this.sname = sname;
	}
	
	void display() {
		 
		System.out.println("Student Id : "+sid);
		System.out.println("Student Name : "+sname); 
		System.out.println("Student City : "+city); 
		System.out.println("---------------------------------------");
	}
	
	
	public static void main(String[] args) { 
		System.out.println("Main method started"); 
		
		//Object Created With The Help Of no-Arg constructor
		Student1 s1 = new Student1(); 
		s1.display(); 

			
        Student1 s2 = new Student1();  
        s2.display();
		
		Student1 s3 = new Student1(111,"Shiv"); 
		s3.display();
		
		
	    	
		System.out.println("Main method ended");
         
	}

}
