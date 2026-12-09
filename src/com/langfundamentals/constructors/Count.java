package com.langfundamentals.constructors;

public class Count { 
	
	 static int cnt = 0; 
	
	Count(){
		cnt++;
	} 
	
	static void display() {
		System.out.println("Number Of Objects are Created in this class : "+cnt);
	}

	public static void main(String[] args) {
        System.out.println("Main method Started"); 
        
        Count c1 = new Count();
        Count c2 = new Count();
        Count c3 = new Count();
        Count c4 = new Count();
        Count c5 = new Count(); 
        
        display();
	}

}
