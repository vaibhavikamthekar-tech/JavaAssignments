package com.langfundamentals;

public class TestDatatypesDemo3 {
     
	static String s1 = "Vinnnu";
	
	public static void main(String[] args) {
     
		String s1 = "Jitendra"; //scp ---> String constant pool ---> Heap Area---> 1 Object created
		String s2 = "jitendra";//o object 
		
		String s3 = "Vaibhavi";//scp --> 1 object
		String s4 ="Vaibhavi"; //0 object 
		
		String s5 = new String("Strinu"); //1 Heap + 1 scp 
		String s6 = "Srinu"; // 0 object 
		
		//local variable you can access directly but if you want to access class level  static data then you must need to
		//print with class name 	and for instance you must need to create object
		System.out.println(TestDatatypesDemo3.s1); //Vinnu 
		System.out.println(s1); //Jitendra
		System.out.println(s2); 
		System.out.println(s3); 
		System.out.println(s4); 
		System.out.println(s5); 
		System.out.println(s6);
		
		
			
		
		
	}

}
