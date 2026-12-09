package com.arrays;  

import java.util.Arrays;

public class BubbleSort1 {

	public static void main(String[] args) {
        
		int[] a = {6,7,8,3,5,1,2};
		
		   int temp = 0; 
		   int count = 0;
		   int count1 = 0;
		   
		   for(int i = 0; i<a.length-1; i++) {  
			   boolean swapped = false;
			   count++;
			   for(int j = 0; j<a.length-1-i; j++) {
				   if( a[j] > a[j+1] ) {   
					   temp = a[j];
					   a[j] = a[j+1];    
         			   a[j+1] = temp;  
         			   swapped = true;
				   }  
				   count1++;
			   }  
			   
			   if(!swapped) {
				   break;
			   }
			   
		   } 
		   System.out.println("Count:"+count); 
		   System.out.println("Count1:"+count1);
		   System.out.println(Arrays.toString(a));
	} 

}

