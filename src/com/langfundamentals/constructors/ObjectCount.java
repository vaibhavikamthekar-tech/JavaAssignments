package com.langfundamentals.constructors;

public class ObjectCount { 
	
	static int c = 0; 
	
	ObjectCount(){
		c++;
	} 
	
	static void output() {
		System.out.println("in this program total number of objects are : "+c); 
		
	}
	

	public static void main(String[] args) {
     System.out.println("Main method started"); 
     
     ObjectCount o1 = new ObjectCount(); 
     ObjectCount o2 = new ObjectCount(); 
     ObjectCount o3 = new ObjectCount(); 
     ObjectCount o4 = new ObjectCount(); 
     ObjectCount o5 = new ObjectCount(); 
     ObjectCount o6 = new ObjectCount(); 
     ObjectCount o7 = new ObjectCount(); 
     output();
     
	}

}
