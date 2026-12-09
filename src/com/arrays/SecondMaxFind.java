package com.arrays;

public class SecondMaxFind {

	public static void main(String[] args) {
    
		int num[] = {10,20,30,40,50,60,80,90,5}; 
		
		int max = Integer.MIN_VALUE;
		int secmax = Integer.MIN_VALUE;
		
		for(int i = 0; i<num.length ; i++) {
		  
			if(num[i]>max) {
				secmax=max;
				max = num[i]; 
				
			}  
			else if(num[i] > secmax && num[i] != max ) {
				secmax = num[i];
			}
			
		}  
		System.out.println("Second Maximum Number is : "+secmax);
		
		
	}

}
