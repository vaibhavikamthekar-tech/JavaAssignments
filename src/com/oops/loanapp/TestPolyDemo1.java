package com.oops.loanapp;

//println  is the method from PrintStream class and there is 10 println methods  with different types of input 
//in PrintStream class so this is the best example of method overloading same method with different arguments
public class TestPolyDemo1 {

	public static void main(String[] args) {
        
       
       TestPolyDemo1 t1 = new TestPolyDemo1(); 
       System.out.println("Main method started");
       System.out.println(t1);  
       System.out.println(123); 
       System.out.println(1233.543); 
       System.out.println(1223456789876L); 
       System.out.println('A'); 
       System.out.println(true); 
       System.out.println(12.3F); 
       char[] ch = {'A' , 'J' , 'T'}; 
       System.out.println(ch);
	}

}
