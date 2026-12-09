package com.langfundamentals.constructors;

public class Employee { 
	
	int eid ;
	String ename;
	double salary;
	long phone; 
	
	//No-arg constructor 
	Employee(){
		System.out.println("No arg constructor"); 
		
		//reassigning the values these are not local variables  because i am not providing datatype i am just reassing the values for instance variable 
       eid = 101;
       ename = "Chaya";
       salary = 200000;
       phone = 6765647687l; 
		
	}  
	
	//Parameterized constructor 
	//this. keyword is for invoke current class object data members 
	//to remove ambiguity we use same variable name if we dont use same variable name then might be multiple number of arguments then it might  e create ambiguity 
	//we use same variable name fir if we give different variable name then we no need to write this keyword so thats why we use 
	//this keyword with same name of variables 
	//for better readability ,ambiguity, flexibility for avoiding confusion we use this keyword with same name of variables  
	
	//if your arguments are different variables, we can store without this keyword also.
	//Then, why we need this, because foe providing better readability and to avoid ambiguity problems in applications
	//ex : if i have 100 arguments in my constructors , we dont know which argument is storing in which variables 
	//this is accepting the values thats why this is the arguments
	Employee(int eid, String ename, double salary, long phone){
		 System.out.println("Parameterized Constructor"); 
		 this.eid = eid;
		 this.ename = ename;
		 this.salary = salary;
		 this.phone = phone;
	}
	
	public static void main(String[] args) {
		System.out.println("Main method started");  
		
		Employee e1 = new Employee(); 
		e1.show();  
		
		Employee e2 = new Employee();
		e2.show();
       
		//These  are Parameter values because this are passing to other 
		Employee e3 = new Employee(100, "vinnu", 800000, 67876865678l); 
		e3.show();
		
	} 
  
    void show() {  
	  
	  System.out.println("***************Employee Info*******************");
	    System.out.println("Employee Id is : "+eid); 
		System.out.println("Employee name is : "+ename); 
		System.out.println("Employee salary is :"+salary); 
		System.out.println("Employee phone num is :"+phone);
	  
  }
	

}
