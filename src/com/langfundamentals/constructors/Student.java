package com.langfundamentals.constructors;

public class Student { 
	
	int sid;
	String sname;  
	
	//if no arg-constructor present in program then default constructor will not call 
	//no arg-constructor  
	Student(){
		System.out.println("This is no-arg constructor");
	} 
	
	//Parameterized Constructor 
	//passed variables in arguments are the local variables there scope limited within the method 
	//to invoke current class object  data members we need to use this. keyword.
	Student(int sid, String sname){
		System.out.println("Parameterized Constructor called"); 
		this.sid= sid;
		this.sname = sname;
		
	}
	

	public static void main(String[] args) {
		
		//Below object is called with the help of default constructor but when we create no arg or parameterized constructor manually 
		//then default constructor will not exist
		//if no one constructor creates manually  then only  default constructor exist by default 
		Student s1 = new Student();  
		System.out.println(s1.sid); 
		System.out.println(s1.sname); 
		
		Student s2 = new Student();//Student() this portion assume as you calling the method  
		s2.sid = 101;
		s2.sname = "Siya";  
		System.out.println(s2.sid); 
		System.out.println(s2.sname); 
		
		Student s3 = new Student(103,"Abhishek"); 
		System.out.println(s3.sid); 
		System.out.println(s3.sname);
		
		
		

	}

}
