package com.oops.loanapp;
//
public class TestPolyDemo4 {

	public static void main(String[] args) {
		
           TestPolyDemo4 t1 = new TestPolyDemo4();
         
         t1.hello("Vinnu"); 
         t1.hello(null);
	} 
	
	void hello(Object o) {
		System.out.println("Hello Method with Object");
	} 
	
	void hello(String s) {
		System.out.println("Hello method with String");
	} 
 
	//If i uncomment this then Ambiguity will occurs and t1.hello(null) throws compile time error because String and Integer are
	//Object type of data type and its both default values are null so when two methods are suitable for method call
//	void hello(Integer i) {
//		System.out.println("Hello method with integer");
//	}

}
