package com.arrays;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
      
		int a[]  = {7,4,8,9,5,3,2,1,6};  
		
		int temp = 0; 
		int count = 0; 
		int count1 = 0; 
		
		for(int i = 0; i<a.length-1; i++) {  
			count++;
			for(int j =0; j<a.length-1 ; j++) {
				if(a[j] > a[j+1]){
					temp = a[j];
					a[j] = a[j+1];
					a[j+1] = temp; 
					
				} 
				count1++;
			} 
			System.out.println(Arrays.toString(a));
		} 
		System.out.println("count : "+count); 
		System.out.println("Count1 : "+count1);
		
		
	}

}
