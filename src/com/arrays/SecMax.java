package com.arrays;

public class SecMax {

	public static void main(String[] args) {
        
		int[] arr = {23,45,54,32,3,456,77,554};
		
		int max = Integer.MIN_VALUE; 
		int smax = Integer.MIN_VALUE; 
		
		
		for(int i = 0; i<arr.length; i++) {
			if(arr[i]>max) { 
				smax = max;
				max = arr[i];
			}  
			else if(arr[i]>smax && arr[i] != max  ) {
				smax = arr[i];
			}
			
		} 
		
//		for(int i =0; i<arr.length; i++) {
//			if(arr[i]>smax && arr[i] != max ) {
//				smax = arr[i] ;
//						
//			}
//		} 
		
		System.out.println(max);  
		System.out.println(smax);
	}

}
