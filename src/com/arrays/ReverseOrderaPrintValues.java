package com.arrays;

//WAP to Print Array in Reverse Order
public class ReverseOrderaPrintValues {

	public static void main(String[] args) {
        
		int[] numbers = {10, 20 , 30, 60, 80};
		
		int rev = 0;
		
		for(int i =numbers.length-1;i>=0;i-- ) {
			
			System.out.print(numbers[i]+" ");
		} 
		
		
		
	}

}
