package com.javaoperators;
//With Arithmetic Operators if our value is  bigger than data type 
//instead of doing type casting we can do with Assignment  Operators
public class TestopDemo2 {

	public static void main(String[] args) {
		
		int result = 5; 
		//Type mismatch cannot convert double to int 
		//result = result +4.5;  
		
		//we did type casting
		//result = (int) (result + 4.5);//12 
		
		//instead of doing type casting with this  narrowing converting double to int means 
		//narrowing process can automatically converts double to int  
		result += 4.5;
		System.out.println(result); 
		
		//result = result - 3.5;
		result -= 3.5; 
		System.out.println(result); 
		
		//result = result * 4.3;
		result *= 4.3;
		System.out.println(result);//64 
		
		//result = result / 3.5; 
		result /= 3.5; 
		System.out.println(result); 
		
		//result = result % 2.5 
		result %= 2.5; 
		System.out.println(result);
	}

}
