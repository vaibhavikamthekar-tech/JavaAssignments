package com.oops.abstraction;

public abstract interface Animal {  
	
	public final static int num = 20;
	public static final String orgName = "Vinnu";
	
	public abstract void sound();
	
	public abstract void eat();
	
	public abstract void walk();  
	
	//To avoid backward compatability we are using default method
	public default void sleep() {
		System.out.println("Animal can sleep"); 
		hello();
	} 
	
	public default void run() {
		System.out.println("Animal can run"); 
		hello();
	}
	
	public static void breath() {
		System.out.println("All Animals must breath");
	} 
	
	
	private void hello() {
		System.out.println("Hello!!"); 
		System.out.println("Hello!!"); 
		System.out.println("Hello!!"); 
		System.out.println("Hello!!"); 
		System.out.println("Hello!!"); 
		System.out.println("Hello!!");
	}
	

}
