package com.javaintroduction;

//we can call static method inside instance method and instance method inside instance method directly
//we can call static method inside static method directly but we cannot call instance method inside static block directly we must need to create object inside static block and with that object reference we can call instance method inside static block 
//but for that we need to create object every time in static method instead of that create object every time inside static method we can create object at top only once with static keyword  then not need to create object every time.
public class Testdemo2 {  
	 
	static Testdemo2 t1 = new Testdemo2();
	
	
	public static void method1() { 
		
		t1.instance1();
		System.out.println("this is first static method");  
		
	} 
	void instance1() {
		 instance2();
		System.out.println("This is first instance method"); 

	} 
	
	public static void method2() {  
		//Testdemo2 t1 = new Testdemo2();
		t1.instance2();
		System.out.println("this is second static method"); 
		
	} 
	
	void instance2() { 
		method3();
		System.out.println("This is second instance method"); 
		
	} 
	 
	public static void method3() { 
		//Testdemo2 t1 = new Testdemo2();
		t1.instance3();
		System.out.println("this is third static method");
		
	}  
	
	void instance3() { 
		method4();
		System.out.println("This is third instance method"); 
		
	}
	
	public static void method4() { 
		//Testdemo2 t1 = new Testdemo2();
		t1.instance4();
		System.out.println("this is fourth static method"); 
		
	}  
	
	void instance4() { 
		method5();
		System.out.println("This is fourth instance method"); 
		
	} 
	public static void method5() { 
		t1.instance5();
		System.out.println("this is fifth static method"); 
		
	} 
	
	void instance5() {
		System.out.println("This is fifth instance method");
	} 
	
	

	public static void main(String[] args) {
		System.out.println( "main method started");  
		Testdemo2.method1(); 
		
		
		System.out.println(" main method ended");
		

	} 
	
}
