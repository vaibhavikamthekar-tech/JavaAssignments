package com.arrays;

public class ProfitLoss {

	public static void main(String[] args) {
        
	  int[] arr = { 10 , 2 , 9 , 6 , 5 , 7 , 9 }; 
	  String[] a = {"Sun","Mond","Tues","Wed","Thirs","Fri","Sat"};
	  
	  int low = 0;
	  int high = 0; 
	  
	  for(int i = 1; i<arr.length; i++) { 
		  for(int j =i+1; j<arr.length; j++)
		 if (arr[i]>arr[j]) {
			 high = arr[i];
		 } 
		 else if(arr[i]<arr[j]) {
			 low = arr[i];
		 }
	  }
	  
	  System.out.println(high); 
	  System.out.println(low);
	}

}
