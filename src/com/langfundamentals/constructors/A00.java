package com.langfundamentals.constructors;

 public class A00 { 
	
	A00(){
		System.out.println("Parent Constructor");
	}
}


class B00 extends A00{
	B00(){
		System.out.println("Child Constructor");
	} 
	
}

 class Main1{

	
	public static void main(String[] args) {
       new B00();
	}

}
