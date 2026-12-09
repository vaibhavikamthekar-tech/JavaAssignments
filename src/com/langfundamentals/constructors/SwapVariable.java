package com.langfundamentals.constructors;
//swap the values
public class SwapVariable { 
	
	int a = 10;
	int b = 20; 
	
	
	
	void show() {
		System.out.println("a = "+a); 
		System.out.println("b = "+b); 
		
//		int temp = a;
//		a=b;
//		b=a; 
		
		a=a^b;
		b=b^a;
		a=a^b; 
		
		System.out.println();
		System.out.println("a = "+a); 
		System.out.println("b = "+b);
	}

	public static void main(String[] args) {
       
		SwapVariable s1 = new SwapVariable(); 
		s1.show();
	}

}
 