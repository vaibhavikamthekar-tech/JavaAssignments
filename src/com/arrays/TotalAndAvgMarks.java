package com.arrays;

public class TotalAndAvgMarks {

	public static void main(String[] args) {
       
		int[] marks = {99,95,94,95,92,98};
	      
		int totalM = 0;  
		
	    for(int i =0; i<marks.length; i++) {
	    	totalM = totalM + marks[i]; 
	    	
	    } 
	    int avg = totalM/marks.length;
	    
	   
	    System.out.println("Total Marks : " + totalM); 
	    System.out.println("Average Marks : "+avg);
	}

}
