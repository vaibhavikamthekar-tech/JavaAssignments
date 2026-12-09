package com.oops;

public class TestEmployee { 
	
	public static void main(String[] args) { 
		
		Employee e2 = new Employee(23,"Female",6.3);  
		System.out.println("***********Accessed Employee class data by using constructors***********");
		System.out.println(e2.getAge()); 
		System.out.println(e2.getGender()); 
		System.out.println(e2.getHeight()); 
		System.out.println(e2);
		
		Employee e1 = new Employee();
		
		
		//Accessing the default data within the package
        e1.id = 101;
        e1.name ="Priya";
        e1.salary = 20000; 
         
        System.out.println("**************Accessed Default data directly from Employee class*************");
        System.out.println(e1.id); 
        System.out.println(e1.name); 
        System.out.println(e1.salary); 
        
        
        //Whenever the data is private we cannot access outside of the class 
        //CE : the field Employy.age is not visible 
        //By using private keyword we can stop the direct access means we can provide the security by using private keyword
//        e1.age = 12;
//        e1.gender = "Female";
//        e1.height = 5.4;  
//        
//        System.out.println(e1.age); 
//        System.out.println(e1.gender); 
//        System.out.println(e1.height);  
     
        
     //and in this way we are able to modify and get the private data using setter and getter methods 
     //in this way we are providing controlled or restrict access to private data by using setter and getter methods 
        System.out.println("************Accessed Private data from Employee class using getter and setter methods********** ");
        e1.setAge(14); 
        System.out.println(e1.getAge());
        
        e1.setGender("Male");
        e1. setHeight(5.7); 
        
        System.out.println(e1.getGender());  
        System.out.println(e1.getHeight());
        
        
	}

}
