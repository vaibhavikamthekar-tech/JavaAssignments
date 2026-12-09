package com.arrays;
//Print which number is repeat maximum time more than half of array length
public class RepeatMoreThanHalfOfArraySize {

	public static void main(String[] args) {
		 int[] n = { 1,1,0,0,0,1,1,1};  
		
		 int count = 0;
		
		 
		 for(int i = 0; i<n.length; i++) {  
			
			 if(n[i]==n[i+1]) {
				 count++;
			 }
		 }  
		 
		 System.out.println(count);
	}

}
