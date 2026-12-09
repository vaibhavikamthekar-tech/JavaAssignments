package com.oops.copy; 

class Employee{ 
	
	int eid ;
	String ename;
	double salary;
	Address1 address1; 
	
	public Employee(int eid, String ename, double salary, Address1 address1) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.salary = salary;
		this.address1 = address1; 
	} 
	
	//copy constructor
	public Employee(Employee e) { 
		
		this.eid = e.eid; 
		this.ename = e.ename;
		this.salary = e.salary;
		this.address1 = new Address1(e.address1);//Deep copy
		
	}

	
} 

class Address1{ 

	String city;
	 
	public Address1(String city) {
		super();
		this.city = city;
	} 
	
	public Address1(Address1 address1) {
		this.city = address1.city;
	}

} 

public class TestDeepCopyDemo1 {

	public static void main(String[] args) { 
		
		Address1 add = new Address1("Hyderabad");
		Employee e1 = new Employee(101,"Chaya",40000.00,add); 
		
		//copy constructor copying one object data into another object without clone 
		Employee e2 = new Employee(e1); 
		System.out.println(e2.eid);  
		System.out.println(e2.ename); 
		System.out.println(e2.salary); 
		System.out.println(e2.address1.city); 
		
		
		//If you want to copy every thing go for deep copy 
		//if you want use shared object for all the objects go for shallow copy
		System.out.println("**********Deep copy not changes the previous object value********");
		e2.address1.city = "Warangal";
		System.out.println(e2.address1.city); 
		System.out.println(e1.address1.city);
		
		
        
	}

}
