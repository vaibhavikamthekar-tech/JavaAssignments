package com.arrays;

public class EvenAndOddNumPrint {

	public static void main(String[] args) {
       
		int[] arr = new int[5];
		
		arr[0] = 20 ;
		arr[1] = 21 ;
		arr[2] = 22;
		arr[3] = 24;
		arr[4] = 25;
		
		System.out.println("Even Numbers From Given Array is : ");
		for(int i = 0; i<arr.length; i++) {
			if(arr[i]%2 == 0) {
				System.out.print(arr[i]+" ");
			}  
			
		} 
        System.out.println();
		System.out.println("Odd Numbers From Given Array is : ");
		for(int i = 0; i<arr.length; i++) {
			if(arr[i]%2 == 1) {
				System.out.print(arr[i]+" ");
			}  
			
		}  
		System.out.println();
		System.out.println("Using For each loop Even Numbers: ");
		for(int a: arr) { 
			if(a%2 == 0) {
			   System.out.print(a+" "); 
			}
		} 
		System.out.println(); 
		
		System.out.println("Address of The Array : " +arr);
	}

}
