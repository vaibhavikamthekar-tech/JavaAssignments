package com.arrays;
//it will print sequentially repeated value
public class PrintRepitingNumbers {

	public static void main(String[] args) {
		 int[] n = { 1, 6, 6, 2, 9, 6, 7, 7, 9, 7, 8,6 };  
		 boolean[] b = new boolean[n.length]; 
		 
		 
		 for (int i = 0; i < n.length; i++) { 
			 
			 
			 if(b[i]) {
				 continue;
			 } 
			 boolean check = false;
			 
		    for (int j = i + 1; j < n.length; j++) { 
				  
				 if(n[i] == n[j]) { 
	    			b[j] = true; 
	    			check = true;
	    		 }
					
			  } 
		    if(check) {
		    	 System.out.println(n[i]);
		     }
			          
		   } 
		 
	}
		
} 
	
//it will print repeated value but not sequentially	

class PrintRepeating2{
	
	public static void main(String[] args) { 
		
	     int[] n = { 1, 6, 6, 2, 9, 6, 7, 7, 9, 7, 8, 6 }; 
	
	     for(int i = 0; i<n.length; i++) {  
	    	 int count = 0;
	    	 for(int j = i+1; j<n.length; j++) {
	    		 if(n[i] == n[j]) { 
	    			 count++;
	    		 }
	    	 }  
	    	 
	    	
	    	 if(count == 1) {
	    		 System.out.println(n[i]);
	    	 }
		
	      }
	}
}
