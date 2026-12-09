package com.arrays;

public class SecondMaxFind1 {

	public static void main(String[] args) {
       
		int[] a = {10,20,40,30,49,46};
		
		
		int max = Integer.MIN_VALUE;  
		int smax = Integer.MIN_VALUE;
		
		for(int i = 0; i<a.length; i++) {
			if(a[i]>max) {
				max = a[i];
				
			} 
			
		} 
		//System.out.println(max); 
		
		for(int i= 0; i<a.length; i++) {
			if(a[i] > smax && a[i] != max ) {
				smax = a[i];
			}
		} 
		System.out.println(smax);
	}

}
