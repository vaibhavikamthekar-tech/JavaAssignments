package com.arrays;

public class PrintTotalAndAvgMarks {

	public static void main(String[] args) {
		
		int[] arr = {99,54,66,67,44,77,90};
		
         
		int tMarks = 0;
		
		
//		for(int i = 0; i<arr.length; i++) {
//			tMarks = tMarks + arr[i];
//		}  
		
		for(int marks : arr) { 
			tMarks = tMarks+marks;  
			
		} 
		int avg = tMarks/arr.length;
		
		int avgMarks = tMarks/arr.length; 
		System.out.println("Total Marks : "+tMarks); 
		System.out.println("Average Marks : "+avg);
		
	}

}
