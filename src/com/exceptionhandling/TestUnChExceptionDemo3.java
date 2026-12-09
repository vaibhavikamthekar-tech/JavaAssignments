package com.exceptionhandling;

public class TestUnChExceptionDemo3 {

	public static void main(String[] args) {
       
		
		  String s1 = "Java";
		  System.out.println(s1.length()); 
		
	  try{
		  String s2 = null; 
		  //null . any operation is called NullPointerException
		  System.out.println(s2.length());//NullPointerException 
		  
	  }catch(Exception e){
	      System.err.println("in catch"); 
		  System.err.println(e.toString());
	  }    
	  
	     String s3 = "Vinnu";
	     System.out.println(s3.charAt(4)); 
	     
	     String s4 = "null";
	     System.out.println(s4.length());
		
		  
	}

}
