package com.arrays;

public class TotalMarksAndAverageMarks {

	public static void main(String[] args) {
		
		int[] marks = { 99 , 98 , 97 , 93 , 92 , 91 };
		System.out.println(marks); 
		
		int total_marks = 0;
		int avg = 0; 
 
		
		for(int i = 0 ; i<marks.length; i++) { 
	        total_marks += marks[i]; 
			System.out.println(marks[i]);
		}  
		avg = total_marks/marks.length;
		
		System.out.println("Total Marks : "+total_marks); 
		System.out.println("Average Marks : "+avg); 
		System.out.println();
		
		double totalM = 0; 
		double avgM = 0;  
		
		for(int mark : marks) {
			totalM = totalM + mark; 
		}  
		avgM = totalM/marks.length;
		
		System.out.println("Total Marks with for each : "+totalM); 
		System.out.println("Average Marks with for each : "+avgM);
		
		
		 

	}

}
