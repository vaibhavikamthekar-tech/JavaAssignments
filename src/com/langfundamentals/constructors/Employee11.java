package com.langfundamentals.constructors;

public class Employee11 { 
	
	int id = 100;
	Employee11(int id){
		id = id;
	} 
	
	Employee11(){
		
	}

	void display() {
		System.out.println(id);
	}
	public static void main(String[] args) {
     
		Employee11 e = new Employee11();
		e.display();
	}

}
