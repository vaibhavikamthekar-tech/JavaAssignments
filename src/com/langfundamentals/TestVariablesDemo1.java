package com.langfundamentals;

//static + instance + local 

public class TestVariablesDemo1 {
   
	//primitive data  + instance 
	int id = 123; 
	
	//object + instance
	String name ="Vaibhavi"; 
	
	//primitive data + static 
	static int orgId = 555; 
	static String orgName = "vcube";
	 
	public static void main(String[] args) {  
		
		//for accessing instance data we need to create object
		 TestVariablesDemo1 t1 = new TestVariablesDemo1(); 
		  
		 System.out.println(t1.id); 
		 System.out.println(t1.name); 
		  
		 
		 TestVariablesDemo1 t2 = new TestVariablesDemo1();  
		 t2.id = 345; 
		 t2.name = "Saishiva"; 
		 
		 System.out.println(t2.id); 
		 System.out.println(t2.name);
		 
		 //static data we can access directly no need to create object  
		 System.out.println("***************************accessing static data directly***************************"); 
		 System.out.println(orgId); 
		 System.out.println(orgName); 
		   
		 System.out.println("************************accessing static data by using class name**************************");
		 System.out.println(TestVariablesDemo1.orgId);
         System.out.println(TestVariablesDemo1.orgName);  
         
         System.out.println("***************************accessing static data by using object reference variable***************************"); 
		 System.out.println(t1.orgId); 
		 System.out.println(t1.orgName);  
		 
		 //for every object static data will be the same
		 System.out.println(t2.orgId); 
		 System.out.println(t2.orgName); 
		 
		 TestVariablesDemo1 t3 = null;
		 
		 
		 System.out.println("___________________________________________________________"); 
		 //static variable will print 
		 System.out.println(t1.orgId); 
		 System.out.println(t2.orgName); 
		 
		 //but instance variable throws null pointer exception 
		 System.out.println(t3.id); 
		 System.out.println(t3.name); 
          
	}

}
