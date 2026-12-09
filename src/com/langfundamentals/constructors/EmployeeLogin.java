package com.langfundamentals.constructors;

public class EmployeeLogin {

	String empName;
	double salary;
	boolean doorPower;
	boolean blocked;

	void checkAccess() {
		System.out.println("Emplotyee name : " + empName);
		System.out.println("Employee Salary : " + salary); 
		System.out.println("Access Granted  : " + (doorPower && !blocked));
	}

	EmployeeLogin(String empName, double salary, boolean doorPower, boolean blocked) {
		this.empName = empName;
		this.salary = salary;
		this.doorPower = doorPower;
		this.blocked = blocked;

	} 
	
	void show() { 	
		System.out.println("Emplotyee name : " + empName);
		System.out.println("Employee Salary : " + salary);
		System.out.println("doorPower :" + doorPower);
		System.out.println("blocked : " + blocked);	
	}

	public static void main(String[] args) {

		EmployeeLogin e1 = new EmployeeLogin("Priya", 400000, true, false);
		e1.checkAccess();

	}

}
